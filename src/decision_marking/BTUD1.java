package decision_marking;

import java.util.Scanner;

public class BTUD1 {
    /*
    * Xây dựng ứng dụng tính tiền vé xe bus, biết vé xe bus là 10000 VND và:
    * - Trẻ con dưới 6 tuổi: miễn phí
    * - Thiếu nhin từ 6 - 18 tuổi: Giảm 50% giá vé
    * - Thanh niên từ 18 - 60 tuổi: Giữ nguyên giá vé
    * - Người già trên 60 tuổi: Miễn phí
    * */
    public static void main(String[] args) {
        final int ticketPrice = 10000;
        int discountPercent;
        // B1: Nhập vào tuổi
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào tuổi của khách hàng: ");
        int age = Integer.parseInt(scanner.nextLine());
        // B2: Kiểm tra tuổi và diều trỉnh mức giảm
        if (age < 6) {
            discountPercent = 100;
        } else if (age < 18) {
            discountPercent = 50;
        } else if (age <= 60) {
            discountPercent = 0;
        } else {
            discountPercent = 100;
        }
        String finalPrice = discountPercent==100 ? "miễn phí" : String.valueOf(ticketPrice * (100 - discountPercent) / 100);
        System.out.printf("Giá vé cuối cùng là %s\n", finalPrice);
    }
}
