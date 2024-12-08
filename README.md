#####Payment Processing System - Task 2
###Project Overview

This project demonstrates the implementation of a Payment Processing System using runtime parameters for variability. The system allows dynamic toggling of features via a runtime.properties file or runtime arguments, providing flexibility and modularity.
Key Features Implemented

    ##Encryption:
    Enables secure data encryption using Base64 encoding. Demonstrates encryption and decryption of sensitive data.

    ##WebUI:
    Launches a menu-driven, console-based user interface for interacting with the system. Options include processing payments and viewing reports.

    ##SMSNotification:
    Simulates sending SMS notifications to users, displaying the recipient's number, message, and delivery confirmation.

The project is built using FeatureIDE with the Runtime Parameters composer, ensuring a modular architecture adaptable to multiple configurations.
Configurations Tested

The system was validated with five typical configurations, showcasing the runtime variability:
##1. BasicConfig

    Features:
        Encryption: true
        WebUI: true
    Purpose: Provides essential security and a basic web interface.

##2. SecureConfig

    Features:
        Encryption: true
        WebUI: true
        SMSNotification: true
    Purpose: Adds SMS notifications for enhanced user communication.

##3. CryptoConfig

    Features:
        Encryption: true
        WebUI: true
        CryptoCurrency: true
    Purpose: Supports cryptocurrency payments with secure encryption.

##4. EnterpriseConfig

    Features:
        All features enabled.
    Purpose: Full-feature setup suitable for enterprise use.

##5. MobileConfig

    Features:
        Encryption: true
        MobileUI: true
        SMSNotification: true
    Purpose: Optimized for mobile platforms with SMS support.

###How to Run
##1. Using Eclipse

    Open the project in Eclipse with FeatureIDE installed.
    Navigate to Run > Run Configurations.
    Under the Arguments tab, provide runtime parameters in the format:

    Encryption=true WebUI=true SMSNotification=false

    Run the program. The output will reflect the enabled features.

##2. Editing runtime.properties

    Locate the runtime.properties file in the working directory:

C:\Users\aayus\Documents\Eclipse with IDE Feature\workspace\Payment Processing Task 1

Edit the file to set desired features, e.g.:

    Encryption=true
    WebUI=true
    SMSNotification=true

    Save the file and re-run the program.

    Note: Changes in runtime.properties may not persist if runtime arguments are used, as they take precedence.

Errors Encountered
##1. Property Reset Issue:

    Problem: Manual edits to runtime.properties were sometimes overwritten during execution.
    Workaround: Use runtime arguments via Eclipse for consistent results.

##2. Runtime Argument Validation:

    Problem: Invalid arguments (e.g., Encryption=abc) caused errors.
    Fix: Added improved error handling in PropertyManager.initialize.

##3. File Location Confusion:

    Problem: The program requires runtime.properties in the working directory.
    Fix: Added debug messages to confirm the file's location during execution.

Development Insights
##1. Parameter Implementation:

    Features (Encryption, WebUI, SMSNotification) were implemented incrementally to ensure proper toggling and validation.

##2. Feature Model:

    Concrete Features:
        Encryption, WebUI, SMSNotification.
    Abstract Features:
        All other domain features (e.g., PushNotification, MobileUI, Dashboard).

##3. Configuration Behavior:

    All configurations behaved as expected, with no unexpected overlaps or errors.

###External Sources

    FeatureIDE Documentation: FeatureIDE GitHub
    Example Projects:
        HelloWorld-RuntimeParameters
        HelloWorld-RuntimeProperties

###Conclusion

The project successfully demonstrates runtime variability using the runtime.properties file and runtime arguments. While manual editing of properties had limitations, runtime configurations worked flawlessly. This project showcases the flexibility and modularity of the system, providing a robust example of feature variability in a software product line.