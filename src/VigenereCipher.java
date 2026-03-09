public class VigenereCipher {

    public static String cipher(String message, String key) {
        String cipher = "";
        int asciiValue;

        for (int i = 0; i < message.length(); i++) {
            if (message.charAt(i) == ' ')
                continue;
            asciiValue = (((message.charAt(i) + ((key.charAt(i % key.length()) - 97) % 26)) - 97) % 26) + 97;
            cipher = cipher + (char) asciiValue;
        }

        return cipher;
    }

    public static void run() {
        System.out.println("\n------------------------------------");
        System.out.println(" Output of Vigenere Cipher Algorithm");
        System.out.println("------------------------------------\n");

        String plainText = "hello world";
        String key       = "byee";

        System.out.println("Original Message: " + plainText);
        System.out.println("Key             : " + key);

        String encryptedMessage = cipher(plainText, key);
        System.out.println("Encoded Message : " + encryptedMessage);
    }
}
