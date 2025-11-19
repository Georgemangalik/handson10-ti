package latihan2_ocp.good;

// Interface untuk abstraksi notification sender
// Dengan interface ini, kita bisa menambah channel baru
// tanpa harus memodifikasi kode yang sudah ada (OCP)
public interface NotificationSender {

    // Mengirim pesan ke recipient
    void send(String recipient, String message);

    // Mengembalikan tipe channel (misal: EMAIL, SMS, WHATSAPP)
    String getType();
}
