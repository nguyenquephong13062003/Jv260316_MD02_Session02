package example;

import java.util.Scanner;

public class Exercise01 {
    // Sử dụng vòng lập for để
    // tính tổng các số từ 1 đến một số nguyên dương N được nhập vào từ người dùng.
    public static void main(String[] args) {
        // B1: Nhập 1 số nguyên dương N
        Scanner scanner= new Scanner(System.in);
        System.out.print("Nhập 1 số nguyên dương N: ");
        int n = Integer.parseInt(scanner.nextLine());
        // B2: Kiểm tra số có hợp lệ không
        if (n < 1) {
            System.err.println("Số nhập vào không hợp lệ");
            System.exit(1);
        }
        // B3: Tính tổng từ 1 đến N (do N ít nhất bằng 1 nên bắt đầu duyệt từ 2)
        int sumN = 1;
        for (int i=2; i<=n; i++) {
            sumN += i;
        }
        // B4: In ra màng hình
        System.out.printf("Tổng các số từ 1 đến %d là: %d\n", n, sumN);
    }

}
