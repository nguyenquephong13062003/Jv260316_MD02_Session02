package exercise;

import java.util.Scanner;

public class BTTH {
    /*
     * Hiển thị menu và thực hiện các chức năng theo menu
     * *************MENU***************
     * 1. Nhập vào 1 số nguyên dương n
     * 2. Tính tổng các số chẵn từ 1 đến n
     * 3. Đếm số lượng số nguyên chia hết cho 3 trong khoảng 1-n
     * 4. In ra các số nguyên tố trong khoảng 1-n
     * 5. In ra các số hoàn hảo trong khoảng 1-n
     * 6. Thoát
     * */
    public static void main(String[] args) {
        // B1. Nhập vào số nguyên dương
        Scanner scanner = new Scanner(System.in);
        // System.out.print("Nhập vào 1 số nguyên dương n: ");
        // int n = Integer.parseInt(scanner.nextLine());
        int n = 0;
        do {
            System.out.println("\n*************MENU***************\n");
            System.out.println("1. Nhập vào 1 số nguyên dương n");
            System.out.println("2. Tính tổng các số chẵn từ 1 đến n");
            System.out.println("3. Đếm số lượng số nguyên chia hết cho 3 trong khoảng 1-n");
            System.out.println("4. In ra các số nguyên tố trong khoảng 1-n");
            System.out.println("5. In ra các số hoàn hảo trong khoảng 1-n");
            System.out.println("6. Thoát");
            System.out.print("\nNhập vào thao tác mong muốn: ");
            int action = Integer.parseInt(scanner.nextLine());
            System.out.print("\n");
            switch (action) {
                case 1:
                    System.out.print("Nhập vào 1 số nguyên dương n: ");
                    n = Integer.parseInt(scanner.nextLine());
                    break;
                case 2:
                    if (n<1) {
                        System.err.println("Hãy nhập 1 số nguyên dương n trước");
                        break;
                    }
                    // B2. Tính tổng các số chẵn từ 1 đến n
                    // Duyệt qua mảng
                    int sumEven = 0;
                    for (int i = 2; i <= n; i+=2) {
                        sumEven += i;
                    }
                    System.out.printf("Tổng các số chẵn từ 1 đến %d là: %d\n",
                            n, sumEven);
                    break;
                case 3:
                    if (n<1) {
                        System.err.println("Hãy nhập 1 số nguyên dương n trước");
                        break;
                    }
                    // B3: Đếm số lượng số nguyên chia hết cho 3 trong khoảng 1-n
                    // Duyệt qua mảng
                    int countDivisibleByThree = 0;
                    for (int i = 3; i <= n; i+=3) {
                        countDivisibleByThree += 1;
                    }
                    System.out.printf("Số lượng số nguyên chia hết cho 3 trong khoảng 1-%d là: %d\n",
                            n, countDivisibleByThree);
                    break;
                case 4:
                    if (n<1) {
                        System.err.println("Hãy nhập 1 số nguyên dương n trước");
                        break;
                    }
                    // B4: In ra các số nguyên tố trong khoảng 1-n
                    // Số nguyên tố là số chỉ chia hết cho 1 và chính nó
                    System.out.printf("Các số nguyên tố trong khoảng 1-%d:\n", n);
                    for (int i = 2; i <= n; i++) {
                        boolean isPrime = true;
                        for (int j = 2; j <= Math.sqrt(i); j++) {
                            if (i % j == 0) {
                                isPrime = false;
                                break;
                            }
                        }
                        if (isPrime) {
                            System.out.printf("\t%d", i);
                        }
                    }
                    System.out.print("\n");
                    break;
                case 5:
                    if (n<1) {
                        System.err.println("Hãy nhập 1 số nguyên dương n trước");
                        break;
                    }
                    // B5: In ra các số hoàn hảo trong khoảng 1-n
                    // n là số hoàn hỏa nếu Tổng tất cả các ước số dương của nó (không tính chính nó) bằng đúng n
                    System.out.printf("Các số hoàn hảo trong khoảng 1-%d:\n", n);

                    for (int i = 2; i <= n; i++) {
                        int sumD = 1;
                        for (int j=2; j<i; j++) {
                            if (i % j == 0) {
                                sumD += j;
                            }
                        }
                        if (sumD == i) {
                            System.out.printf("\t%d", i);
                        }
                    }
                    System.out.print("\n");
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.err.println("Nhập vào số từ 1-6");
            }
        } while (true);
    }
}
