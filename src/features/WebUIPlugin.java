package features;

public class WebUIPlugin implements FeaturePlugin {
    @Override
    public void execute() {
        System.out.println("WebUI feature enabled and launched.");
        System.out.println("Welcome to the Payment Processing System!");
        System.out.println("1. Process Payment");
        System.out.println("2. View Reports");
        System.out.println("3. Exit");
        System.out.println("Please select an option:");
    }
}
