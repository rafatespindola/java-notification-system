package notify;

import notify.dto.DataEmail;
import notify.dto.DataWhatsapp;
import notify.sender.EmailNotify;
import notify.sender.WhatsappNotify;
import notify.service.NotificationService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EmailNotify email = new EmailNotify();
        WhatsappNotify whatsapp = new WhatsappNotify();

        NotificationService<DataEmail> emailNotification = new NotificationService<>(email);
        NotificationService<DataWhatsapp> wppNotification = new NotificationService<>(whatsapp);

        DataEmail dataEmail = new DataEmail(
                "Assunto de email",
                "Bom dia, isso é uma mensagem de email",
                "remetente@empresa.com",
                List.of("rafael@teles.com", "destinatario@empresa.com")
        );

        DataWhatsapp dataWhatsapp = new DataWhatsapp(
                "Oi, bom dia, tudo bem?",
                "(48) 9 9999-8877",
                "(11) 9 7777-6655"
        );

        emailNotification.notify(dataEmail);
        wppNotification.notify(dataWhatsapp);
    }
}
