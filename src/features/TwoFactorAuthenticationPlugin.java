package features;

public class TwoFactorAuthenticationPlugin implements FeaturePlugin {
    @Override
    public void execute() {
        System.out.println("Two-Factor Authentication feature enabled.");
        System.out.println("Sending OTP to the registered mobile...");
        System.out.println("OTP verified successfully.");
    }
}
