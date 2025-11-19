package latihan3_lsp.bad;

// Implementation normal, tetapi tetap berada pada folder "bad" 
// karena parent class masih punya kontrak yang tidak jelas (LSP violation)
public class EmailSender extends NotificationSender {

    public EmailSender() {
        super("EmailSender");
    }

    @Override
    public boolean send(String recipient, String message) {
        System.out.println("✓ Notification sent via EMAIL to " + recipient);
        return true; // Sesuai kontrak minimal: return boolean
    }
}
