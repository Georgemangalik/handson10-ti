package latihan2_ocp.good;

// Implementation untuk WhatsApp channel
// INI CHANNEL BARU! Tidak perlu modify NotificationService → OCP
public class WhatsAppSender implements NotificationSender {

    @Override
    public void send(String recipient, String message) {
        System.out.println("[WhatsApp] Sending to: " + recipient + " | Content: " + message);
    }

    @Override
    public String getType() {
        return "WhatsApp";
    }
}
