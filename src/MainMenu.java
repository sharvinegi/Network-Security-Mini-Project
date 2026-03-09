import java.util.Scanner;

public class MainMenu {

    public static void printMenu() {
        System.out.println("\n====================================");
        System.out.println("  Network Security Algorithms Project");
        System.out.println("  B.Tech CSE (AI-ML) | Semester 8");
        System.out.println("  Sharvi Negi | Roll No: 2021911");
        System.out.println("====================================");
        System.out.println("  Select an algorithm to run:\n");
        System.out.println("  1.  Caesar Cipher");
        System.out.println("  2.  Hill Cipher");
        System.out.println("  3.  Playfair Cipher");
        System.out.println("  4.  RSA Algorithm");
        System.out.println("  5.  Diffie-Hellman");
        System.out.println("  6.  Simplified DES (S-DES)");
        System.out.println("  7.  Simplified AES (S-AES)");
        System.out.println("  8.  Transposition Cipher");
        System.out.println("  9.  Vigenere Cipher");
        System.out.println("  0.  Exit");
        System.out.println("====================================");
        System.out.print("  Enter your choice: ");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("\n[!] Invalid input. Please enter a number between 0 and 9.");
                choice = -1;
                continue;
            }

            switch (choice) {
                case 1:
                    CaesarCipher.run();
                    break;
                case 2:
                    HillCipher.run();
                    break;
                case 3:
                    PlayfairCipher.run();
                    break;
                case 4:
                    RSA.run();
                    break;
                case 5:
                    DiffieHellman.run();
                    break;
                case 6:
                    SDES.run();
                    break;
                case 7:
                    SAES.run();
                    break;
                case 8:
                    TranspositionCipher.run();
                    break;
                case 9:
                    VigenereCipher.run();
                    break;
                case 0:
                    System.out.println("\n  Exiting... Thank you!\n");
                    break;
                default:
                    System.out.println("\n[!] Invalid choice. Please select between 0 and 9.");
            }

            if (choice != 0) {
                System.out.println("\n[Press ENTER to return to the menu...]");
                scanner.nextLine();
            }

        } while (choice != 0);

        scanner.close();
    }
}
