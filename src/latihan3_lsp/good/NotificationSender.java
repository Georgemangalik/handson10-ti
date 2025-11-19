package latihan3_lsp.good;

// Parent class dengan CLEAR CONTRACT
// Semua subclass HARUS mengikuti contract ini
public abstract class NotificationSender {
    protected String senderName;

    public NotificationSender(String senderName) {
        this.senderName = senderName;
    }

    /*
     * CONTRACT dari method send():
     *
     * Precondition:
     * - recipient tidak boleh null
     * - message tidak boleh null
     *
     * Postcondition:
     * - Return true jika berhasil kirim notification
     * - Return false jika gagal (TIDAK BOLEH THROW EXCEPTION)
     *
     * Catatan:
     * - Semua subclass wajib mengikuti kontrak ini
     * - Tidak boleh surprise behavior (misalnya throw exception)
     */
    public abstract boolean send(String recipient, String message);

    public String getType() {
        return senderName;
    }

    // Helper method agar subclass lebih mudah menaati contract
    protected boolean validate(String recipient, String message) {
        return recipient != null && message != null;
    }
}
