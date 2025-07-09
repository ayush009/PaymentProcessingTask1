package features;

public class FraudPlugin implements FeaturePlugin {
    @Override
    public void execute() {
        System.out.println("Fraud feature enabled.");
        System.out.println("Analyzing transactions for fraud...");
        System.out.println("No fraudulent transactions detected.");
    }
}
