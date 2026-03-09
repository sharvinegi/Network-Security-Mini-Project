public class CaesarCipher {

    public static String encrypt(String message, int key) {
        String cipher = "";
        char newCharacter;
        int asciiValue;

        for (int i = 0; i < message.length(); i++) {
            asciiValue = (((message.charAt(i) + key) - 97) % 26) + 97;
            newCharacter = (char) asciiValue;
            cipher = cipher + newCharacter;
        }

        return cipher;
    }

    public static String decrypt(String codedMessage, int key) {
        return encrypt(codedMessage, 26 - key);
    }

    public static void run() {
        System.out.println("\n------------------------------------");
        System.out.println(" Output of Caesar Cipher Algorithm");
        System.out.println("------------------------------------\n");

        String text = "byeworld"; // lowercase text
        int k = 3;

        System.out.println("Original text  : " + text);

        String encryptedMessage = encrypt(text, k);
        System.out.println("Key            : " + k);
        System.out.println("Encoded message: " + encryptedMessage);
        System.out.println("Decoded message: " + decrypt(encryptedMessage, k));
    }
}
