package latihan3_lsp.good;

// Implementation yang FOLLOWS contract
public class EmailSender extends NotificationSender {

    public EmailSender() {
        super("EmailSender");
    }

    @Override
    public boolean send(String recipient, String message) {
        // Validate input sesuai contract
        if (!validate(recipient, message)) {
            return false;
        }

        // Simulate sending email
        System.out.println("[EmailSender] ✓ Notification sent to: " + recipient);
        return true;
    }
}
