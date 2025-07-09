package features;

import java.util.Base64;

public class EncryptionPlugin implements FeaturePlugin {
    @Override
    public void execute() {
        System.out.println("Encryption feature enabled.");
        String plaintext = "SensitiveData";
        String encrypted = Base64.getEncoder().encodeToString(plaintext.getBytes());
        System.out.println("Encrypted Data: " + encrypted);
        String decrypted = new String(Base64.getDecoder().decode(encrypted));
        System.out.println("Decrypted Data: " + decrypted);
    }
}
