package latihan3_lsp.bad;

// Implementation yang MELANGGAR LSP
// Class ini throw exception padahal parent expect send() to work
public class ReadOnlySender extends NotificationSender {

    public ReadOnlySender() {
        super("ReadOnlySender");
    }

    @Override
    public boolean send(String recipient, String message) {
        // LSP VIOLATION: Parent expected send() to always work safely,
        // tetapi subclass ini justru melempar exception.
        throw new UnsupportedOperationException("This sender is read-only!");
    }
}
