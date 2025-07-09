package features;

public class ReportsPlugin implements FeaturePlugin {
    @Override
    public void execute() {
        System.out.println("Reports feature enabled.");
        System.out.println("Generating monthly sales report...");
        System.out.println("Report generated successfully!");
    }
}
