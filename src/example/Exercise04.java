package example;

import java.util.Scanner;

public class Exercise04 {
    // Kiểm tra tính hợp lệ của tam giác
    public static void main(String[] args) {
        // B1: Nhập 3 cạnh của 1 tam giác
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập giá trị 3 cạch của tam giác:");
        System.out.print("\t- Cạnh thứ nhất: ");
        int sideOne = Integer.parseInt(scanner.nextLine());
        System.out.print("\t- Cạnh thứ hai: ");
        int sideTwo = Integer.parseInt(scanner.nextLine());
        System.out.print("\t- Cạnh thứ ba: ");
        int sideThree = Integer.parseInt(scanner.nextLine());
        // B2: sắp xếp lại thứ tự 3 cạnh sideOne>=sideTwo>=sideThree
        if (sideOne < sideTwo) {
            int temp = sideOne;
            sideOne = sideTwo;
            sideTwo = temp;
        }
        if (sideOne < sideThree) {
            int temp = sideOne;
            sideOne = sideThree;
            sideThree = temp;
        }
        if (sideTwo < sideThree) {
            int temp = sideTwo;
            sideTwo = sideThree;
            sideThree = temp;
        }
        // B2: Kiểm tra tam giác
        if (sideOne>sideTwo+sideThree) {
            // Tam giác không hợp lệ khi có 1 cạnh lớn hơn tổng 2 cạch còn lại
            System.out.println("Ba cạnh không tạo thành tam giác.");
        } else if (sideOne == sideTwo && sideTwo == sideThree) {
            // Tam giác đều khi 3 cạnh bằng nhau là TH đặc biệt của tam giác cân và không vuông
            System.out.println("Đây là tam giác đều.");
        } else if (sideOne==sideTwo || sideTwo==sideThree) {
            // Tam giác cân khi 2 trong 3 cạnh bàng nhau. Ngoài ra không thể có tam giác vuông cân với 3 cạnh là số nguyên
            System.out.println("Đây là tam giác cân.");
        } else if (sideOne * sideOne == sideTwo*sideTwo + sideThree*sideThree) {
            // Tam giác vuông khi bình phương 1 cạnh bàng tổng bình phương 2 cạnh còn lại
            System.out.println("Đây là tam giác vuông.");
        } else {
            System.out.println("Đây là tam giác thường.");
        }
    }
}
