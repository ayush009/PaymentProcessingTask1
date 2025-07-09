package features;

public class SMSNotificationPlugin implements FeaturePlugin {
    @Override
    public void execute() {
        System.out.println("SMS Notifications feature enabled.");
        System.out.println("Sending SMS to +123456789: Your transaction is complete.");
        System.out.println("SMS sent successfully.");
    }
}
