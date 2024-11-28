package properties;

public class Main {

    public static void main(String[] args) {
        // Initialize runtime parameters from arguments
        PropertyManager.initialize(args);

        // Check and execute features based on runtime parameters
        if (PropertyManager.getProperty("Encryption")) {
            enableEncryption();
        }

        // Debug: Print the state of WebUI before invoking its logic
        System.out.println("WebUI is set to: " + PropertyManager.getProperty("WebUI"));

        if (PropertyManager.getProperty("WebUI")) {
            launchWebUI();
        } else {
            System.out.println("WebUI feature is disabled.");
        }

        if (PropertyManager.getProperty("SMSNotification")) {
            enableSMSNotifications();
        } else {
            System.out.println("SMS Notifications are disabled.");
        }

        // Optional: Save the updated runtime properties
        PropertyManager.saveProperties();

        // Debug: Print all currently active properties
        System.out.println("\n--- Current Properties ---");
        PropertyManager.printProperties();
    }

    // Example methods to simulate features
    private static void enableEncryption() {
        System.out.println("Encryption feature enabled.");
        // Add logic for enabling encryption
    }

    private static void launchWebUI() {
        System.out.println("WebUI feature enabled and launched.");
        // Add logic to initialize and display the web UI
    }

    private static void enableSMSNotifications() {
        System.out.println("SMS Notifications feature enabled.");
        // Add logic for sending SMS notifications
    }
}
