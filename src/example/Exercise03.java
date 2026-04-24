package example;

import java.util.Scanner;

public class Exercise03 {
    // Tính tổng các chữ số của một số nguyên
    public static void main(String[] args) {
        // B1: Nhập 1 số nguyên
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào 1 số nguyên: ");
        long n = Long.parseLong(scanner.nextLine());
        // B2: Chuyển số nguyên về nguyên dương
        if (n < 0) {
            n *= -1;
        }
        // B3: Tính tổng các chữ số của N bằng vòng lặp while
        int sumN = 0;
        while (n != 0) {
            sumN += (int)(n % 10);
            n /= 10;
        }
        // B4: In ra màng hình
        System.out.printf("Tổng các chữ số của %d là: %d\n",n, sumN);
    }
}
