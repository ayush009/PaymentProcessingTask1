package properties;

import features.*;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // List of enabled features (can be dynamically loaded from config or hardcoded for now)
        List<FeaturePlugin> enabledPlugins = new ArrayList<>();

        // Add plugins based on configuration
        enabledPlugins.add(new EncryptionPlugin());
        enabledPlugins.add(new WebUIPlugin());
        enabledPlugins.add(new SMSNotificationPlugin());
        enabledPlugins.add(new ReportsPlugin());
        enabledPlugins.add(new FraudPlugin());
        enabledPlugins.add(new TwoFactorAuthenticationPlugin());

        // Execute all enabled plugins
        for (FeaturePlugin plugin : enabledPlugins) {
            plugin.execute();
        }
    }
}
