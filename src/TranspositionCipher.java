import java.util.*;

public class TranspositionCipher {

    static char[][] textTable;

    public static void fillTable(String plainText, String key) {
        int i;
        int keyLength    = key.length();
        int textLength   = plainText.length();
        int numberOfRows = textLength % keyLength == 0
                ? textLength / keyLength
                : (textLength / keyLength) + 1;

        textTable = new char[numberOfRows][keyLength];

        for (i = 0; i < textLength; i++)
            textTable[i / keyLength][i % keyLength] = plainText.charAt(i);

        if (textLength % keyLength != 0) {
            int spacesToFill = keyLength - (i % keyLength);
            while (spacesToFill != 0) {
                textTable[numberOfRows - 1][keyLength - spacesToFill] = (char) (123 - spacesToFill);
                spacesToFill--;
            }
        }

        System.out.println("  Message Table:");
        for (char[] arr : textTable)
            System.out.println("  " + Arrays.toString(arr));
    }

    public static int findMaxInKey(String key) {
        int max = Character.getNumericValue(key.charAt(0));
        for (int i = 1; i < key.length(); i++)
            if (Character.getNumericValue(key.charAt(i)) > max)
                max = Character.getNumericValue(key.charAt(i));
        return max;
    }

    public static String prepareText(String plainText) {
        StringBuilder newText = new StringBuilder();
        for (int i = 0; i < plainText.length(); i++)
            if (plainText.charAt(i) != ' ')
                newText.append(plainText.charAt(i));
        return newText.toString();
    }

    public static String cipher(String key) {
        StringBuilder cipherText = new StringBuilder();
        int maxInKey = findMaxInKey(key);
        for (int i = 1; i <= maxInKey; i++)
            for (int j = 0; j < textTable.length; j++)
                cipherText.append(textTable[j][key.indexOf(String.valueOf(i))]);
        return cipherText.toString();
    }

    public static void run() {
        System.out.println("\n------------------------------------");
        System.out.println(" Output of Transposition Cipher Algorithm");
        System.out.println("------------------------------------\n");

        String message = "attack postponed until yesterday";
        String key     = "4312567";

        String text = prepareText(message);
        System.out.println("Original Message: " + message);
        System.out.print("Key             : ");
        for (int i = 0; i < key.length(); i++)
            System.out.print(key.charAt(i) + " ");
        System.out.println("\n");

        fillTable(text, key);

        System.out.println("\nCipher Text     : " + cipher(key));
    }
}
