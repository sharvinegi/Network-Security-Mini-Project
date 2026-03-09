public class DiffieHellman {

    static int P;
    static int G;

    public static int keyGeneration(int privateKey) {
        return (int) Math.pow(G, privateKey) % P;
    }

    public static int getSecretKey(int key, int privateKey) {
        return (int) Math.pow(key, privateKey) % P;
    }

    public static void run() {
        System.out.println("\n------------------------------------");
        System.out.println(" Output of Diffie-Hellman Algorithm");
        System.out.println("------------------------------------\n");

        P = 23;
        G = 5;

        System.out.println("Shared value P : " + P);
        System.out.println("Shared value G : " + G);
        System.out.println();

        int a = 4; // client private key
        int b = 3; // server private key

        System.out.println("Client Private Key : " + a);
        System.out.println("Server Private Key : " + b);
        System.out.println();

        int x = keyGeneration(a); // client public key
        int y = keyGeneration(b); // server public key

        System.out.println("Client Public Key  : " + x + "  (sent to Server)");
        System.out.println("Server Public Key  : " + y + "  (sent to Client)");
        System.out.println();

        int kA = getSecretKey(y, a); // client secret key
        int kB = getSecretKey(x, b); // server secret key

        System.out.println("Client Secret Key  : " + kA);
        System.out.println("Server Secret Key  : " + kB);
        System.out.println("\n=> Shared secret keys match: " + (kA == kB));
    }
}
