import java.util.Scanner;

public class DiffieHellman
{
        // Hàm lũy thừa modulo: tính a^x mod n
        public static long modexp(long a, long x, long n) {
            long r = 1;              // kết quả ban đầu = 1
            while (x > 0) {
                // nếu x lẻ thì nhân thêm a
                if (x % 2 == 1) {
                    r = (r * a) % n;
                }
                // bình phương cơ số
                a = (a * a) % n;
                // chia 2 số mũ
                x = x / 2;
            }
            return r;
        }
        public static void main(String[] args) {
            // Nhập dữ liệu
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhập số nguyên tố q: ");
            long q = sc.nextLong();

            System.out.print("Nhập số sinh a: ");
            long a = sc.nextLong();

            System.out.print("Nhập khóa bí mật xA của An: ");
            long xA = sc.nextLong();

            System.out.print("Nhập khóa bí mật xB của Ba: ");
            long xB = sc.nextLong();
            long yA = modexp(a, xA, q); // khóa công khai của An
            long yB = modexp(a, xB, q); // khóa công khai của Ba

            long K_from_A = modexp(yB, xA, q);
            long K_from_B = modexp(yA, xB, q);

            System.out.println("yA = " + yA);
            System.out.println("yB = " + yB);
            System.out.println("K (An tính) = " + K_from_A);
            System.out.println("K (Ba tính) = " + K_from_B);
        }
}


