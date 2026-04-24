package example;

import java.util.Scanner;

public class Exercise06 {
    // Xác định số Armstrong trong khoảng từ 0 đến N
    public static void main(String[] args) {
        // B1: Nhập vào N
        Scanner scanner= new Scanner(System.in);
        System.out.print("Nhập 1 số nguyên dương N: ");
        int n = Integer.parseInt(scanner.nextLine());
        // B2: Kiểm tra số có hợp lệ không
        if (n < 1) {
            do {
                System.err.println("Số nhập vào không hợp lệ");
                System.out.print("\nNhập lại số nguyên dương N: ");
                n = Integer.parseInt(scanner.nextLine());
            } while (n < 1);
        }
        // B3: In ra số Armstrong
        System.out.printf("Các số Armstrong trong khoảng từ 0 đến %d là:", n);
        for (int i=0; i<=n; i++) {
            int numberDigits = 1;
            int level = 10;
            while (i >= level) {
                numberDigits += 1;
                level *= 10;
            }
            int sumPowerDigits = 0;
            int temp = i;
            while (temp > 0) {
                int digits = temp % 10;
                int powerDigits = digits;
                for (int j=1; j<numberDigits; j++) {
                    powerDigits *= digits;
                }
                sumPowerDigits += powerDigits;
                temp /= 10;
            }
            if (sumPowerDigits == i) {
                System.out.printf(" %d", i);
            }
        }
        System.out.print("\n");
    }
}
