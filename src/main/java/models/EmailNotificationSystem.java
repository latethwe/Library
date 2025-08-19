package models;


interface NotificationSystem {
    void notifyMember(String email, String message);
}

public class EmailNotificationSystem {
    public void sendEmail(String email, String message) {
        System.out.println("Email sent to " + email + ": " + message);
    }
}

class EmailNotificationAdapter implements NotificationSystem {
    private EmailNotificationSystem emailSystem;

    public EmailNotificationAdapter(EmailNotificationSystem emailSystem) {
        this.emailSystem = emailSystem;
    }

    @Override
    public void notifyMember(String email,  String message) {
        emailSystem.sendEmail(email, message);
    }
}
