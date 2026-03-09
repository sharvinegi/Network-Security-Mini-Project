public class RSA {

    static long cipherText;
    static long originalText;

    public static long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static long modInverse(long e, long phi) {
        long t = 0, newT = 1;
        long r = phi, newR = e;

        while (newR != 0) {
            long quotient = r / newR;

            long tempT = t;
            t = newT;
            newT = tempT - quotient * newT;

            long tempR = r;
            r = newR;
            newR = tempR - quotient * newR;
        }

        if (r > 1) {
            throw new ArithmeticException("e has no modular inverse");
        }

        if (t < 0) {
            t += phi;
        }

        return t;
    }

    public static long modPow(long base, long exponent, long modulus) {
        long result = 1;
        base = base % modulus;

        while (exponent > 0) {
            if ((exponent & 1) == 1) {
                result = (result * base) % modulus;
            }
            exponent = exponent >> 1;
            base = (base * base) % modulus;
        }

        return result;
    }

    public static long encrypt(long plainText, long e, long n) {
        cipherText = modPow(plainText, e, n);
        return cipherText;
    }

    public static long decrypt(long cipherText, long d, long n) {
        originalText = modPow(cipherText, d, n);
        return originalText;
    }

    public static void run() {
        System.out.println("\n------------------------------------");
        System.out.println(" Output of RSA Algorithm");
        System.out.println("------------------------------------\n");

        final long p = 73;
        final long q = 233;
        final long n = p * q;
        final long phi = (p - 1) * (q - 1);

        System.out.println("Prime p        : " + p);
        System.out.println("Prime q        : " + q);
        System.out.println("n = p * q      : " + n);
        System.out.println("phi(n)         : " + phi);

        long e = 2;
        while (e < phi && gcd(e, phi) != 1) {
            e++;
        }
        System.out.println("Public key e   : " + e);

        long d = modInverse(e, phi);
        System.out.println("Private key d  : " + d);

        long message = 5267;
        System.out.println("\nMessage        : " + message);

        long encrypted = encrypt(message, e, n);
        System.out.println("Encoded as     : " + encrypted);

        long decrypted = decrypt(encrypted, d, n);
        System.out.println("Decoded as     : " + decrypted);
    }
}