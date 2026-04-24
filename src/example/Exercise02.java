package example;

import java.util.Scanner;

public class Exercise02 {
    // Tìm số ngày trong tháng
    public static void main(String[] args) {
        // B1: Nhập vào tháng
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào tháng trpng năm (1-12): ");
        int month = Integer.parseInt(scanner.nextLine());
        // B2: Kiểm tra số ngày bàng switch-case
        String day = "";
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12:
                day = "31 ngày";
                break;
            case 2:
                day = "28 hoặc 29 ngày";
                break;
            case 4, 6, 9, 11:
                day = "30 ngày";
                break;
            default:
                System.err.println("Tháng không hợp lệ.");
                System.exit(1);
        }
        // B3: In ra màng hình
        System.out.printf("Tháng %d có %s\n",month, day);
    }
}
