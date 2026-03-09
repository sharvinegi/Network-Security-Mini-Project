import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SAES {

    public static final int[] mix = {0, 4, 8, 12, 3, 7, 11, 15, 6, 2, 14, 10, 5, 1, 13, 9};

    public static final Map<String, String> sBox;
    static {
        sBox = new HashMap<String, String>();
        sBox.put("0000", "1001"); sBox.put("0001", "0100");
        sBox.put("0010", "1010"); sBox.put("0011", "1011");
        sBox.put("0100", "1101"); sBox.put("0101", "0001");
        sBox.put("0110", "1000"); sBox.put("0111", "0101");
        sBox.put("1000", "0110"); sBox.put("1001", "0010");
        sBox.put("1010", "0000"); sBox.put("1011", "0011");
        sBox.put("1100", "1100"); sBox.put("1101", "1110");
        sBox.put("1110", "1111"); sBox.put("1111", "0111");
    }

    public static String[] getOddWord(String[] word1, String[] word2) {
        return xor(word1, word2);
    }

    public static String[] getEvenWord(String[] word1, String[] word2, int wordNumber) {
        String[] temp = {"1000", "0000"};
        if (wordNumber == 4)
            temp[0] = "0011";
        return xor(xor(word1, temp), subNib(rotNib(word2)));
    }

    public static String[] combineWords(String[] word1, String[] word2) {
        return new String[]{word1[0], word1[1], word2[0], word2[1]};
    }

    private static String[] rotNib(String[] word) {
        return new String[]{word[1], word[0]};
    }

    private static String[] subNib(String[] word) {
        String[] subWord = new String[word.length];
        for (int i = 0; i < word.length; i++)
            subWord[i] = sBox.get(word[i]);
        return subWord;
    }

    private static void shiftRow(String[] word) {
        String temp = word[1];
        word[1] = word[3];
        word[3] = temp;
    }

    private static String[] xor(String[] word1, String[] word2) {
        int n = word1.length;
        String[] xorWord = new String[n];
        for (int i = 0; i < n; i++) {
            int xorInDecimal = Integer.parseInt(word1[i], 2) ^ Integer.parseInt(word2[i], 2);
            String xorInBinary = Integer.toBinaryString(xorInDecimal);
            xorWord[i] = "0".repeat(4 - xorInBinary.length()) + xorInBinary;
        }
        return xorWord;
    }

    private static String[] multiply(int[][] S) {
        String[] sDash = new String[4];
        String binaryString;

        binaryString = Integer.toBinaryString(S[0][0] ^ (mix[S[1][0]]));
        sDash[0] = "0".repeat(4 - binaryString.length()) + binaryString;

        binaryString = Integer.toBinaryString((mix[S[0][0]]) ^ S[1][0]);
        sDash[1] = "0".repeat(4 - binaryString.length()) + binaryString;

        binaryString = Integer.toBinaryString(S[0][1] ^ (mix[S[1][1]]));
        sDash[2] = "0".repeat(4 - binaryString.length()) + binaryString;

        binaryString = Integer.toBinaryString((mix[S[0][1]]) ^ S[1][1]);
        sDash[3] = "0".repeat(4 - binaryString.length()) + binaryString;

        return sDash;
    }

    private static String[] applyRound1(String[] word, String[] key) {
        String[] subWord = subNib(word);
        shiftRow(subWord);
        int[][] S = {
            {Integer.parseInt(subWord[0], 2), Integer.parseInt(subWord[1], 2)},
            {Integer.parseInt(subWord[2], 2), Integer.parseInt(subWord[3], 2)}
        };
        String[] sDash = multiply(S);
        return xor(sDash, key);
    }

    private static String[] applyFinalRound(String[] word, String[] key) {
        String[] subWord = subNib(word);
        shiftRow(subWord);
        return xor(subWord, key);
    }

    public static String[] encrypt(String[] plainText, String[] key0, String[] key1, String[] key2) {
        String[] round0 = xor(plainText, key0);
        String[] round1 = applyRound1(round0, key1);
        return applyFinalRound(round1, key2);
    }

    public static void run() {
        System.out.println("\n------------------------------------");
        System.out.println(" Output of Simplified AES (S-AES)");
        System.out.println("------------------------------------\n");

        String[] plainText = {"1101", "0111", "0010", "1000"};
        String[] key       = {"0100", "1010", "1111", "0101"};

        String[] w0 = {key[0], key[1]};
        String[] w1 = {key[2], key[3]};
        String[] w2 = getEvenWord(w0, w1, 2);
        String[] w3 = getOddWord(w2, w1);
        String[] w4 = getEvenWord(w2, w3, 4);
        String[] w5 = getOddWord(w4, w3);

        String[] key0 = combineWords(w0, w1);
        String[] key1 = combineWords(w2, w3);
        String[] key2 = combineWords(w4, w5);

        String[] encodedMessage = encrypt(plainText, key0, key1, key2);

        System.out.println("Plain Text (nibbles) : " + Arrays.toString(plainText));
        System.out.println("Key        (nibbles) : " + Arrays.toString(key));
        System.out.println();
        System.out.println("Round Key 0: " + Arrays.toString(key0));
        System.out.println("Round Key 1: " + Arrays.toString(key1));
        System.out.println("Round Key 2: " + Arrays.toString(key2));
        System.out.println();
        System.out.println("Cipher Text (nibbles): " + Arrays.toString(encodedMessage));
    }
}
