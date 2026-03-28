package notify.sender;

import notify.dto.DataEmail;

public class EmailNotify implements NotificationMethod<DataEmail> {

    @Override
    public void notify(DataEmail data) {
        System.out.println("---Email notification---" + "\n" +
                "Subject: " + data.getSubject() + "\n" +
                "Mesage: " + data.getMesage() + "\n" +
                "From: " + data.getFrom() + "\n" +
                "To: " + data.getTo() + "\n");
    }
}
