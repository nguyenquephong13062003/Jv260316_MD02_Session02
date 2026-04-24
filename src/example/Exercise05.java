package example;

import java.util.Scanner;

public class Exercise05 {
    // Đọc số thành chữ (3 chữ số)
    public static void main(String[] args) {
        // B1: Nhập số
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào 1 số từ 100 đến 999: ");
        int number = Integer.parseInt(scanner.nextLine());
        // Kiểm tra số có hợp lệ không
        if (number < 100 || number > 999) {
            System.err.println("Số nhập vào không hợp lệ");
            System.exit(1);
        }
        // Tách số ra thành 3 số có một chữ số
        int units = number % 10;
        number /= 10;
        int tens = number % 10;
        int hundreds = number / 10;
        // Đọc số
        System.out.print("Số đã nhập (thành chữ): ");
        // hàng trăm
        switch (hundreds) {
            case 1:
                System.out.print("Một trăm");
                break;
            case 2:
                System.out.print("Hai trăm");
                break;
            case 3:
                System.out.print("Ba trăm");
                break;
            case 4:
                System.out.print("Bốn trăm");
                break;
            case 5:
                System.out.print("Năm trăm");
                break;
            case 6:
                System.out.print("Sáu trăm");
                break;
            case 7:
                System.out.print("Bảy trăm");
                break;
            case 8:
                System.out.print("Tám trăm");
                break;
            default:
                // Số hàng trăm chỉ từ 1->9
                System.out.print("Chín trăm");
        }
        // Hàng chục
        switch (tens) {
            case 0:
                if (units != 0) {
                    System.out.print(" lẻ");
                }
                break;
            case 1:
                System.out.print(" mười");
                break;
            case 2:
                System.out.print(" hai mươi");
                break;
            case 3:
                System.out.print(" ba mươi");
                break;
            case 4:
                System.out.print(" bốn mươi");
                break;
            case 5:
                System.out.print(" năm mươi");
                break;
            case 6:
                System.out.print(" sáu mươi");
                break;
            case 7:
                System.out.print(" bảy mươi");
                break;
            case 8:
                System.out.print(" tám mươi");
                break;
            default:
                System.out.print(" chín mươi");
        }
        // Hàng đơn vị
        switch (units) {
            case 1:
                if (tens < 2) {
                    System.out.println(" một.");
                } else {
                    System.out.println(" mốt.");
                }
                break;
            case 2:
                System.out.println(" hai.");
                break;
            case 3:
                System.out.println(" ba.");
                break;
            case 4:
                System.out.println(" bốn.");
                break;
            case 5:
                System.out.println(" năm.");
                break;
            case 6:
                System.out.println(" sáu.");
                break;
            case 7:
                System.out.print(" bảy");
                break;
            case 8:
                System.out.println(" tám.");
                break;
            case 9:
                // Số hàng trăm chỉ từ 1->9
                System.out.println(" chín.");
                break;
            default:
                System.out.println(".");
        }
    }
}
