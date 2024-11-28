####Payment Processing System - Task 2
###Project Overview

This project demonstrates the implementation of a Payment Processing System using runtime parameters for variability. The system allows dynamic toggling of features via a runtime.properties file or runtime arguments.
Key Features Implemented:

    Encryption: Enables secure data encryption.
    WebUI: Launches a web-based user interface.
    SMSNotification: Sends SMS notifications.

The project is designed as a FeatureIDE project with the Runtime Parameters composer, making it modular and adaptable to different configurations.
Configurations Tested

The system was tested with five typical configurations to verify runtime variability:
##1. BasicConfig

    Features:
        Encryption: true
        WebUI: true
    Purpose: Provides essential security and web interface.

##2. SecureConfig

    Features:
        Encryption: true
        WebUI: true
        SMSNotification: true
    Purpose: Adds SMS notifications for enhanced communication.

##3. CryptoConfig

    Features:
        Encryption: true
        WebUI: true
        CryptoCurrency: true
    Purpose: Supports cryptocurrency payments with secure encryption.

##4. EnterpriseConfig

    Features:
        All features enabled.
    Purpose: Full-feature setup for enterprise use.

##5. MobileConfig

    Features:
        Encryption: true
        MobileUI: true
        SMSNotification: true
    Purpose: Optimized for mobile platforms.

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

Note: Changes in runtime.properties may not always persist due to internal program logic prioritizing runtime arguments.
Errors Encountered

    #Property Reset Issue:
        Manual edits to runtime.properties were sometimes overwritten during execution.
        Workaround: Use runtime arguments via Eclipse for consistent results.

    #Runtime Argument Validation:
        Invalid arguments (e.g., Encryption=abc) caused errors.
        Fix: Improved error handling in PropertyManager.initialize.

    #File Location Confusion:
        The program requires runtime.properties in the working directory.
        Fix: Debug messages added to confirm file location.

##Development Insights

    #Parameter Implementation:
        Features (Encryption, WebUI, SMSNotification) were implemented one by one, ensuring proper toggling and validation.

    #Feature Model:
        Concrete features: Encryption, WebUI, SMSNotification.
        Abstract features: All other domain features (e.g., PushNotification, MobileUI).

    #Configuration Behavior:
        Configurations behaved as expected, with no unexpected overlaps.

##External Sources

    FeatureIDE Documentation: FeatureIDE GitHub
    Example Projects: HelloWorld-RuntimeParameters, HelloWorld-RuntimeProperties.

##Conclusion

The project successfully demonstrates runtime variability using the runtime.properties file and runtime arguments. While the manual property editing feature had limitations, runtime configurations worked flawlessly, showcasing the flexibility and modularity of the system.