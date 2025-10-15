public class RSA_By_Algorithm {

    // Thuật toán lũy thừa nhanh (modexp) dựa vào ảnh bạn gửi
    public static long modexp(long a, long x, long n) {
        long r = 1;
        while (x > 0) {
            if (x % 2 == 1) {   // nếu x lẻ
                r = (r * a) % n;
            }
            a = (a * a) % n;    // bình phương cơ số
            x = x / 2;          // giảm mũ đi một nửa
        }
        return r;
    }

    // Thuật toán Euclid mở rộng
    public static long[] extendedEuclid(long m, long b) {
        long A1 = 1, A2 = 0, A3 = m;
        long B1 = 0, B2 = 1, B3 = b;

        while (true) {
            if (B3 == 0) {
                return new long[]{A3, A1, A2}; // gcd(m, b), x, y
            }
            if (B3 == 1) {
                return new long[]{B3, B1, B2}; // gcd=1, nghịch đảo chính là B2
            }
            long Q = A3 / B3;
            long T1 = A1 - Q * B1;
            long T2 = A2 - Q * B2;
            long T3 = A3 - Q * B3;

            A1 = B1; A2 = B2; A3 = B3;
            B1 = T1; B2 = T2; B3 = T3;
        }
    }

    // Tìm nghịch đảo modulo từ Euclid mở rộng
    public static long modInverse(long e, long phi) {
        long[] vals = extendedEuclid(phi, e); // gcd, x, y với: x*phi + y*e = gcd
        long y = vals[2]; // y chính là nghịch đảo của e mod phi
        if (y < 0) {
            y += phi; // đưa về số dương
        }
        return y;
    }

    public static void main(String[] args) {
        // Dữ liệu đề: p=31, q=47, e=43, M=53
        long p = 31, q = 47, e = 43, M = 53;

        long n = p * q;                 // n = 1457
        long phi = (p - 1) * (q - 1);   // phi(n) = 1380

        // Tìm d
        long d = modInverse(e, phi);

        // In khóa
        System.out.println("Khóa công khai (e, n) = (" + e + ", " + n + ")");
        System.out.println("Khóa bí mật (d, n)   = (" + d + ", " + n + ")");

        // Mã hóa
        long C = modexp(M, e, n);
        System.out.println("Mã hóa: C = " + C);

        // Giải mã
        long M_decrypted = modexp(C, d, n);
        System.out.println("Giải mã: M = " + M_decrypted);
    }
}
