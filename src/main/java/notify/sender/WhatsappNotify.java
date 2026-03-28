package notify.sender;

import notify.dto.DataWhatsapp;

public class WhatsappNotify implements NotificationMethod<DataWhatsapp> {

    @Override
    public void notify(DataWhatsapp data) {
        System.out.println("---Whatsapp notification---" +  "\n" +
                "From: " + data.getFrom() + "\n" +
                "To: " + data.getTo() + "\n" +
                "Message: " + data.getMessage() + "\n");
    }
}
