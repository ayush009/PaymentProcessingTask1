📲 Payment Processing System
📄 Project Overview

This project implements a Payment Processing System as a software product line, designed to offer flexible configurations tailored to various levels of security, payment methods, and user interfaces. Built with FeatureIDE in Eclipse, the system is modular, allowing for adaptability across different use cases, including basic payment functionality, heightened security, and cryptocurrency support.
⚙️ Configuration Details

###Here are the configurations available in the system, each with its own specific feature set:
##1. BasicConfig

    PaymentMethod: CreditCard, BankTransfer
    Security: Encryption, AccessControl
    UserInterface: WebUI
    Purpose: Provides basic payment processing with essential security and a web interface.

##2. SecureConfig

    PaymentMethod: CreditCard, PayPal, BankTransfer
    Security: Encryption, FraudDetection, TwoFactorAuthentication, AccessControl, Tokenization
    UserInterface: WebUI, MobileUI
    Notifications: EmailNotification, SMSNotification
    Purpose: Enhanced configuration with advanced security features, multi-channel user interface, and multiple payment options.

##3. CryptoConfig

    PaymentMethod: CreditCard, Cryptocurrency
    Security: Encryption, AccessControl, Tokenization
    UserInterface: WebUI, MobileUI
    Purpose: Supports cryptocurrency payments with security enhancements.

##4. EnterpriseConfig

    Features: All available features enabled.
    Purpose: Comprehensive setup suitable for enterprise-level use, covering all payment methods, security measures, and user interfaces.

##5. MobileConfig

    PaymentMethod: MobileWallet, PayPal
    Security: Encryption, AccessControl
    UserInterface: MobileUI
    Notifications: PushNotification
    Purpose: Mobile-optimized configuration with wallet support, a mobile-friendly UI, and push notifications.

### Instructions to Run

Follow these steps to run the Payment Processing System:

    Open the Project in Eclipse with FeatureIDE installed.
    Locate the Main Class:
        Package: Payment Processing Task 1
  
    Select the Desired Configuration in the Configuration Editor.
    Run the Project:
        The application will adapt to the selected configuration, enabling only the features specified in that setup.

### Encountered Bugs

    FeatureIDE Editor Display Issue: Initially, certain features were not displaying correctly in the Configuration Editor. Switching to the "Configuration Tree" tab resolved this, allowing all features to be visible and selectable.
    Feature Selection Consistency: Occasionally, manually selected features showed inconsistencies. This was resolved by double-checking in the Configuration Statistics panel and re-saving the configurations.

## External Sources

No external code or libraries were used in this project. The implementation was built from scratch, adhering to the project requirements and utilizing Java and FeatureIDE.