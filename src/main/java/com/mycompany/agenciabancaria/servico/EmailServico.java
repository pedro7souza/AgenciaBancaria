package com.mycompany.agenciabancaria.servico;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;

public class EmailServico {

    // Configure via variáveis de ambiente SMTP_USER e SMTP_PASS ou preencha localmente antes de rodar (não envie senhas reais ao GitHub)
    private static final String REMETENTE = System.getenv("SMTP_USER") != null ? System.getenv("SMTP_USER") : "pedro7.souza@alunos.ifsuldeminas.edu.br";
    private static final String SENHA_APP = System.getenv("SMTP_PASS") != null ? System.getenv("SMTP_PASS") : "nper jywo xwic qkbp";

    public static boolean enviarEmailRecuperacao(String destinatario, String nomeUsuario, String linkRecuperacao) {
        System.out.println("==========================================================");
        System.out.println("[RECUPERAÇÃO DE SENHA] Para: " + destinatario);
        System.out.println("[LINK DE ACESSO]: " + linkRecuperacao);
        System.out.println("==========================================================");

        if (REMETENTE.equals("seuemail@gmail.com") || SENHA_APP.equals("sua_senha_de_app")) {
            System.out.println("Aviso: SMTP_USER/SMTP_PASS não configurados. Use o link impresso acima no console.");
            return false;
        }

        // 1ª Tentativa: Porta 587 (STARTTLS)
        if (tentarEnvio(destinatario, nomeUsuario, linkRecuperacao, "587", false)) {
            return true;
        }

        // 2ª Tentativa: Porta 465 (SSL) caso a porta 587 esteja bloqueada pelo firewall/rede
        if (tentarEnvio(destinatario, nomeUsuario, linkRecuperacao, "465", true)) {
            return true;
        }

        System.err.println("Aviso: Não foi possível conectar ao servidor SMTP (portas 587 e 465 bloqueadas pela rede). Utilize o link exibido acima.");
        return false;
    }

    private static boolean tentarEnvio(String destinatario, String nomeUsuario, String linkRecuperacao, String porta, boolean usarSsl) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", porta);
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
        props.put("mail.smtp.connectiontimeout", "5000");
        props.put("mail.smtp.timeout", "5000");
        props.put("mail.smtp.writetimeout", "5000");

        if (usarSsl) {
            props.put("mail.smtp.ssl.enable", "true");
            props.put("mail.smtp.socketFactory.port", porta);
            props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        } else {
            props.put("mail.smtp.starttls.enable", "true");
        }

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(REMETENTE, SENHA_APP);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(REMETENTE));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            message.setSubject("Recuperação de Senha - Sistema Bancário");

            String corpoHtml = "<div style='font-family: Arial, sans-serif; color: #1E293B;'>"
                    + "<h2 style='color: #0F2C59;'>Recuperação de Senha</h2>"
                    + "<p>Olá, <strong>" + nomeUsuario + "</strong>.</p>"
                    + "<p>Recebemos uma solicitação para redefinir a senha da sua conta no Sistema de Gestão Bancária.</p>"
                    + "<p>Clique no botão abaixo para cadastrar uma nova senha (válido por 30 minutos):</p>"
                    + "<p><a href='" + linkRecuperacao + "' style='background-color: #0F2C59; color: #FFFFFF; padding: 12px 20px; text-decoration: none; border-radius: 6px; display: inline-block;'>Redefinir Minha Senha</a></p>"
                    + "<p style='font-size: 12px; color: #64748B;'>Caso não tenha solicitado esta alteração, ignore este e-mail.</p>"
                    + "</div>";

            message.setContent(corpoHtml, "text/html; charset=utf-8");
            Transport.send(message);
            return true;
        } catch (MessagingException e) {
            System.err.println("Falha ao enviar via porta " + porta + ": " + e.getMessage());
            return false;
        }
    }
}