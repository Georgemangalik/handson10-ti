package latihan2_ocp.bad;

// Class ini MELANGGAR OCP karena setiap channel baru harus modify code ini
public class NotificationService {

    public void sendNotification(String message, String type, String recipient) {

        if (type == null || message == null || recipient == null) {
            System.out.println("Error: parameter tidak boleh null!");
            return;
        }

        // Masalah: If-else chain yang terus bertambah setiap ada channel baru
        if (type.equalsIgnoreCase("EMAIL")) {
            System.out.println("Sending EMAIL to: " + recipient);
            System.out.println("Content: " + message);

        } else if (type.equalsIgnoreCase("SMS")) {
            System.out.println("Sending SMS to: " + recipient);
            System.out.println("Content: " + message);

        } else {
            System.out.println("Error: Unsupported notification type -> " + type);
            System.out.println("Setiap channel baru harus tambah else-if baru → MELANGGAR OCP!");
        }

        // Catatan:
        // Bagaimana kalau mau tambah WhatsApp? Harus tambah else if baru!
        // Bagaimana kalau mau tambah Telegram? Harus tambah else if baru!
        // Setiap channel baru = MODIFY existing code = MELANGGAR OCP
    }
}
