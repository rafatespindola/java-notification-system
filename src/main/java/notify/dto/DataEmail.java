package notify.dto;

import java.util.List;

public class DataEmail {
    private String subject;
    private String mesage;
    private String from;
    private List<String> to;

    public DataEmail(String subject, String mesage, String from, List<String> to) {
        this.subject = subject;
        this.mesage = mesage;
        this.from = from;
        this.to = to;
    }

    public String getSubject() {
        return subject;
    }

    public String getMesage() {
        return mesage;
    }

    public String getFrom() {
        return from;
    }

    public List<String> getTo() {
        return to;
    }
}
