####Payment Processing System - Task 4
###Project Overview

###This project demonstrates the implementation of a Payment Processing System using preprocessors to enable and disable features at compile time. The system supports variability through configurations defined in FeatureIDE, with at least 6 concrete features being implemented:

    #Encryption
    #WebUI
    #SMSNotification
    #Reports
    #Fraud Detection
    #Two-Factor Authentication

##The project illustrates how preprocessors can be leveraged to manage features efficiently, ensuring modularity and avoiding dead code.
Configurations Tested

##The system was tested with the following configurations:
#1. BasicConfig

##Features Enabled: Encryption, WebUI
Purpose: Provides essential security and a basic web interface for users.
Output Highlights:

    Encryption enabled with data encryption and decryption.
    WebUI launched with the user interface.

#2. SecureConfig

Features Enabled: Encryption, WebUI, SMSNotification, Fraud Detection
Purpose: Adds SMS notifications and fraud detection for enhanced security.
Output Highlights:

    Encryption and WebUI features as in BasicConfig.
    SMS notifications feature sends a mock transaction confirmation.
    Fraud detection analyzes transactions for potential fraud.

#3. CryptoConfig

Features Enabled: Encryption, WebUI, CryptoCurrency
Purpose: Supports cryptocurrency payments with secure encryption.
Output Highlights:

    Encryption enabled.
    Placeholder for CryptoCurrency functionality.

#4. EnterpriseConfig

Features Enabled: All features.
Purpose: Full-feature setup for enterprise-level payment systems.
Output Highlights:

    All features enabled, including encryption, WebUI, SMSNotification, Reports, Fraud Detection, and Two-Factor Authentication.

#5. MobileConfig

Features Enabled: Encryption, SMSNotification, MobileUI
Purpose: Optimized for mobile platforms with notifications.
Output Highlights:

    Encryption and SMS notifications enabled.
    Placeholder for MobileUI functionality.

###Implemented Features
#1. Encryption

Functionality:

    Encrypts sensitive data using Base64 encoding.
    Decrypts data for secure transmission.
    Example Output:

Encryption feature enabled.
Encrypted Data: U2Vuc2l0aXZlRGF0YQ==
Decrypted Data: SensitiveData

#2. WebUI

Functionality:

    Simulates a console-based user interface.
    Displays options such as "Process Payment," "View Reports," and "Exit."
    Example Output:

WebUI feature enabled and launched.
Welcome to the Payment Processing System!
1. Process Payment
2. View Reports
3. Exit
Please select an option:

#3. SMSNotification

Functionality:

    Simulates sending SMS notifications.
    Sends a mock transaction confirmation message to a specified phone number.
    Example Output:

SMS Notifications feature enabled.
Sending SMS to +123456789: Your transaction is complete.
SMS sent successfully.

#4. Reports

Functionality:

    Generates a mock monthly sales report.
    Example Output:

Reports feature enabled.
Generating monthly sales report...
Report generated successfully!

#5. Fraud Detection

Functionality:

    Analyzes transactions for potential fraud.
    Displays results of fraud analysis.
    Example Output:

Fraud feature enabled.
Analyzing transactions for fraud...
No fraudulent transactions detected.

#6. Two-Factor Authentication

Functionality:

    Simulates two-factor authentication using an OTP.
    Sends OTP and verifies it.
    Example Output:

Two-Factor Authentication feature enabled.
Sending OTP to the registered mobile...
OTP verified successfully.

How to Run
1. Using Configurations in Eclipse

    Open the project in Eclipse with FeatureIDE installed.
    Select a configuration (e.g., BasicConfig, SecureConfig) from the Configuration Editor.
    Run the program. The output will reflect the features enabled in the selected configuration.

2. Modifying the runtime.properties File

    Locate the runtime.properties file in the project directory.
    Modify the feature values (true or false) as needed, e.g.:

Encryption=true
WebUI=true
SMSNotification=false
Reports=true
FraudDetection=false
TwoFactorAuthentication=true

    Save the file and re-run the program.

Errors Encountered
Base64 Error:

    Issue: Errors in Base64 usage due to incorrect imports.
    Fix: Imported java.util.Base64.

Manual Changes in runtime.properties Overwritten:

    Issue: Properties reverted unexpectedly.
    Fix: Ensured the program does not overwrite unchanged properties.

Preprocessor Challenges:

    Issue: Managing nested annotations in FeatureIDE.
    Fix: Simplified preprocessor logic to reduce complexity.

Development Insights
Preprocessor Advantages:

    Improved modularity and reduced runtime overhead.
    Features not selected in the configuration are excluded from compilation, avoiding dead code.

Features Implementation:

    Implemented Encryption, WebUI, SMSNotification, Reports, Fraud Detection, and Two-Factor Authentication with preprocessor directives.

Localization of Feature Logic:

    Logic for each feature is centralized in corresponding methods, e.g., enableEncryption, launchWebUI.

Presence Conditions:

    No complex presence conditions were identified due to a clear separation of feature logic.

External Sources

    FeatureIDE Documentation: Official documentation and example projects.
    Java Documentation: For Base64 encoding and other utilities.

##Conclusion

The Payment Processing System demonstrates the effective use of preprocessors for feature variability. By enabling and disabling features at compile time, the project ensures efficient code management and modularity, showcasing the advantages of preprocessor directives over runtime parameters.