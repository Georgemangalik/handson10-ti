package latihan1_srp.bad;

// Class ini MELANGGAR SRP karena memiliki terlalu banyak tanggung jawab
public class NotificationService {

    public void sendNotification(String message, String type, String recipient) {

        // 1. TANGGUNG JAWAB: Validasi message
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        // 2. TANGGUNG JAWAB: Format message
        String formattedMessage = message.toUpperCase() + 
                " [SENT AT: " + System.currentTimeMillis() + "]";

        // 3. TANGGUNG JAWAB: Kirim berdasarkan type (EMAIL atau SMS)
        if (type.equalsIgnoreCase("EMAIL")) {
            System.out.println("Sending EMAIL to: " + recipient);
            System.out.println("Content: " + formattedMessage);

        } else if (type.equalsIgnoreCase("SMS")) {
            System.out.println("Sending SMS to: " + recipient);
            System.out.println("Content: " + formattedMessage);

        } else {
            System.out.println("Unknown notification type: " + type);
            return;
        }

        // 4. TANGGUNG JAWAB: Logging
        System.out.println("LOG: Notification sent - Type: " + type);

        // 5. TANGGUNG JAWAB: Save to database
        System.out.println("DB: Saving notification record...");
    }
}
