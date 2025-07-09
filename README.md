## Task 5 - Black-Box Framework

This task extends the Payment Processing System using a plugin-based framework.

### Framework Architecture
Each feature implements a common interface `FeaturePlugin` with a method `execute()`. The main application loads only the selected features as plugins and executes them, ensuring clean modularization.

### Implemented Features
- `EncryptionPlugin`
- `WebUIPlugin`
- `SMSNotificationPlugin`
- `ReportsPlugin`
- `FraudPlugin`
- `TwoFactorAuthenticationPlugin`

### Feature Model
All above features are marked as **concrete** in `model.xml`. All others are **abstract**.

### Configurations Tested
- ✅ `BasicConfig.xml`: Encryption, WebUI
- ✅ `SecureConfig.xml`: Encryption, WebUI, SMS
- ✅ `CryptoConfig.xml`: Placeholder logic
- ✅ `EnterpriseConfig.xml`: All plugins
- ✅ `MobileConfig.xml`: MobileUI (placeholder), Encryption, SMS

### Observations
- Plugin creation time: ~10 minutes each
- Interface stability: `FeaturePlugin` stayed consistent across features
- Framework changes: Minimal; plugin list and interface
- Errors: None found during testing
- Scaling: Easy to add new features by implementing the `FeaturePlugin` interface

### Conclusion
This black-box plugin framework approach provides better modularity, easier testing, and clean feature encapsulation compared to preprocessor-based logic.
