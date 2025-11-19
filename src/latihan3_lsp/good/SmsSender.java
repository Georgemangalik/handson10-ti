package latihan3_lsp.good;

// Implementation yang FOLLOWS contract
public class SmsSender extends NotificationSender {

    public SmsSender() {
        super("SmsSender");
    }

    @Override
    public boolean send(String recipient, String message) {
        // Validate input sesuai contract
        if (!validate(recipient, message)) {
            return false;
        }

        // Simulate sending SMS
        System.out.println("[SmsSender] ✓ Notification sent to: " + recipient);
        return true;
    }
}
