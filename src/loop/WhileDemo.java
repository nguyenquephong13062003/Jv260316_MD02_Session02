package loop;

import java.util.Scanner;

public class WhileDemo {
    public static void main(String[] args) {
        //Chưa biết trước số lần lặp
        // Nhập vào số nguyên từ bàn phím, tính tổng các số, dùng khi nhập 0
        int number = 1, sum = 0;
        Scanner scanner = new Scanner(System.in);
        while (number != 0) {
            System.out.print("Nhập vào 1 số: ");
            number = Integer.parseInt(scanner.nextLine());
            sum += number;
        }
        System.out.println("Tổng các số nuyeb6 vừa nhập là: " + sum);
    }
}
