package properties;

public class Main {

    public static void main(String[] args) {
        // Initialize runtime parameters from arguments
        PropertyManager.initialize(args);

        // Check and execute features based on runtime parameters
        if (PropertyManager.getProperty("Encryption")) {
            enableEncryption();
        }

        if (PropertyManager.getProperty("WebUI")) {
            System.out.println("WebUI is set to: " + PropertyManager.getProperty("WebUI"));
            launchWebUI();
        } else {
            System.out.println("WebUI feature is disabled.");
        }

        if (PropertyManager.getProperty("SMSNotification")) {
            enableSMSNotifications();
        } else {
            System.out.println("SMS Notifications are disabled.");
        }

        // Save the updated runtime properties
        PropertyManager.saveProperties();

        // Print all currently active properties
        System.out.println("\n--- Current Properties ---");
        PropertyManager.printProperties();
    }

    // Encryption logic
    private static void enableEncryption() {
        System.out.println("Encryption feature enabled.");

        // Example encryption logic
        String plaintext = "SensitiveData";
        String encrypted = java.util.Base64.getEncoder().encodeToString(plaintext.getBytes());
        System.out.println("Encrypted Data: " + encrypted);

        // Decryption logic
        String decrypted = new String(java.util.Base64.getDecoder().decode(encrypted));
        System.out.println("Decrypted Data: " + decrypted);
    }

    // Web UI simulation
    private static void launchWebUI() {
        System.out.println("WebUI feature enabled and launched.");
        
        // Simulate a console-based UI
        System.out.println("Welcome to the Payment Processing System!");
        System.out.println("1. Process Payment");
        System.out.println("2. View Reports");
        System.out.println("3. Exit");
        System.out.println("Please select an option:");
    }

    // SMS Notification logic
    private static void enableSMSNotifications() {
        System.out.println("SMS Notifications feature enabled.");

        // Simulate sending SMS
        String phoneNumber = "+123456789";
        String message = "Your transaction is complete.";
        System.out.println("Sending SMS to " + phoneNumber + ": " + message);

        // Simulated delivery confirmation
        System.out.println("SMS sent successfully.");
    }
}
