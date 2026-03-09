import java.util.*;

public class PlayfairCipher {

    static char[][] table = new char[5][5];
    static HashMap<Character, int[]> keyMap = new HashMap<>();

    public static void fillTable(String keyword) {
        char e;
        int j, skipped = 0;

        for (j = 0; j < keyword.length(); j++) {
            e = keyword.charAt(j);
            if (!keyMap.containsKey(e)) {
                keyMap.put(e, new int[]{(j - skipped) / 5, (j - skipped) % 5});
                table[(j - skipped) / 5][(j - skipped) % 5] = e;
            } else {
                skipped++;
            }
        }

        j = j - skipped;

        for (char i = 'a'; i <= 'z'; i++) {
            if ((keyMap.containsKey(i)) || (i == 'j'))
                continue;
            table[j / 5][j % 5] = i;
            keyMap.put(i, new int[]{j / 5, j % 5});
            j++;
        }
    }

    public static String splitText(String text) {
        String newText = "";
        int count = 0;
        char e;

        for (int i = 0; i < text.length(); i++) {
            e = text.charAt(i);
            if (e == ' ')
                continue;
            else if (count == 2) {
                newText += " " + e;
                count = 1;
            } else if ((count == 1) && (e == text.charAt(i - 1))) {
                newText += "x " + e;
                count = 1;
            } else {
                newText += e;
                count++;
            }
        }

        return count % 2 == 0 ? newText : newText + "x";
    }

    public static String cipher(String pairedText) {
        String cipherText = "";
        int[] first, second;
        char a, b;

        for (int i = 0; i < pairedText.length(); i++) {
            a = pairedText.charAt(i);
            if (pairedText.charAt(i) == ' ')
                continue;
            b = pairedText.charAt(i + 1);

            if (a == 'j') a = 'i';
            if (b == 'j') b = 'i';

            first = keyMap.get(a);
            second = keyMap.get(b);

            if (first[0] == second[0]) {
                cipherText += table[first[0]][(first[1] + 1) % 5];
                cipherText += table[second[0]][(second[1] + 1) % 5];
            } else if (first[1] == second[1]) {
                cipherText += table[(first[0] + 1) % 5][first[1]];
                cipherText += table[(second[0] + 1) % 5][second[1]];
            } else {
                cipherText += table[first[0]][second[1]];
                cipherText += table[second[0]][first[1]];
            }

            i++;
        }

        return cipherText;
    }

    public static void run() {
        System.out.println("\n------------------------------------");
        System.out.println(" Output of Playfair Cipher Algorithm");
        System.out.println("------------------------------------\n");

        // Reset state for clean re-run
        table = new char[5][5];
        keyMap = new HashMap<>();

        String keyword = "cowards";
        String plainText = "we will plan tomorrow to attack yesterday";

        fillTable(keyword);

        System.out.println("Key Table:");
        for (char[] row : table)
            System.out.println("  " + Arrays.toString(row));

        System.out.println("\nKeyword        : " + keyword);
        System.out.println("Original Message: " + plainText);
        System.out.println("Cipher Text    : " + cipher(splitText(plainText)));
    }
}
