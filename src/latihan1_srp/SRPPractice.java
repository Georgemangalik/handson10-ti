package latihan1_srp;

// ==========================
// BAD PRACTICE (Melanggar SRP)
// ==========================
class BadNotificationService {

    public void sendNotification(String message, String type, String recipient) {

        // 1. Validasi
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("Message cannot be empty");
        }

        // 2. Formatting
        String formatted = message.toUpperCase() + " [SENT AT: " + System.currentTimeMillis() + "]";

        // 3. Send via Email
        if (type.equals("EMAIL")) {
            System.out.println("Sending EMAIL to: " + recipient);
            System.out.println("Content: " + formatted);
        }

        // 4. Send via SMS
        else if (type.equals("SMS")) {
            System.out.println("Sending SMS to: " + recipient);
            System.out.println("Content: " + formatted);
        }

        // 5. Logging
        System.out.println("LOG: Notification sent - Type: " + type);

        // 6. Save to DB
        System.out.println("DB: Saving notification record...");
    }
}



// ==========================
// GOOD PRACTICE (Mengikuti SRP)
// ==========================

// 1. Validator
class MessageValidator {
    public void validate(String message) {
        if (message == null || message.isEmpty()) {
            throw new IllegalArgumentException("[Validator] Message cannot be empty");
        }
        System.out.println("[Validator] Message validated successfully");
    }
}

// 2. Formatter
class MessageFormatter {
    public String format(String message) {
        String out = message.toUpperCase() + " [SENT AT: " + System.currentTimeMillis() + "]";
        System.out.println("[Formatter] Message formatted: " + out);
        return out;
    }
}

// 3. Email sender
class EmailSender {
    public void send(String recipient, String message) {
        System.out.println("[EmailSender] Sending EMAIL to: " + recipient);
        System.out.println("[EmailSender] Content: " + message);
    }
}

// 4. SMS sender
class SmsSender {
    public void send(String recipient, String message) {
        System.out.println("[SmsSender] Sending SMS to: " + recipient);
        System.out.println("[SmsSender] Content: " + message);
    }
}

// 5. Logger
class NotificationLogger {
    public void log(String type, String recipient) {
        System.out.println("[Logger] LOG: Notification sent - Type: " + type + " to " + recipient);
    }
}

// 6. Repository
class NotificationRepository {
    public void save(String type, String recipient, String message) {
        System.out.println("[Repository] DB: Saving notification record...");
    }
}

// 7. ORCHESTRATOR
class NotificationService {

    private MessageValidator validator;
    private MessageFormatter formatter;
    private EmailSender emailSender;
    private SmsSender smsSender;
    private NotificationLogger logger;
    private NotificationRepository repository;

    public NotificationService(
            MessageValidator validator,
            MessageFormatter formatter,
            EmailSender emailSender,
            SmsSender smsSender,
            NotificationLogger logger,
            NotificationRepository repository
    ) {
        this.validator = validator;
        this.formatter = formatter;
        this.emailSender = emailSender;
        this.smsSender = smsSender;
        this.logger = logger;
        this.repository = repository;
    }

    public void sendNotification(String message, String type, String recipient) {

        validator.validate(message);
        String formatted = formatter.format(message);

        if (type.equals("EMAIL")) {
            emailSender.send(recipient, formatted);
        } else if (type.equals("SMS")) {
            smsSender.send(recipient, formatted);
        }

        logger.log(type, recipient);
        repository.save(type, recipient, formatted);
    }
}



// ======================================
// MAIN PROGRAM — DEMO BOTH BAD & GOOD SRP
// ======================================
public class SRPPractice {
    public static void main(String[] args) {

        System.out.println("=== BAD PRACTICE: Melanggar SRP ===\n");

        BadNotificationService badService = new BadNotificationService();
        badService.sendNotification("Hello World", "EMAIL", "user@example.com");

        System.out.println("\n" + "=".repeat(70));
        System.out.println("=== GOOD PRACTICE: Mengikuti SRP ===\n");

        // GOOD PRACTICE Dependencies
        MessageValidator validator = new MessageValidator();
        MessageFormatter formatter = new MessageFormatter();
        EmailSender emailSender = new EmailSender();
        SmsSender smsSender = new SmsSender();
        NotificationLogger logger = new NotificationLogger();
        NotificationRepository repo = new NotificationRepository();

        // ORCHESTRATOR
        NotificationService goodService = new NotificationService(
                validator, formatter, emailSender, smsSender, logger, repo
        );

        goodService.sendNotification("Hello World", "EMAIL", "user@example.com");

        System.out.println("\n--- Keuntungan Setelah Refactoring ---");
        System.out.println("✓ Easy to understand");
        System.out.println("✓ Easy to test");
        System.out.println("✓ Easy to maintain");
        System.out.println("✓ Reusable");
        System.out.println("✓ Low coupling");
    }
}
