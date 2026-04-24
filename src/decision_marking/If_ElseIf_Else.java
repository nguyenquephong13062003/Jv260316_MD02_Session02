package decision_marking;

import java.util.Scanner;

public class If_ElseIf_Else {
    public static void main(String[] args) {
        // 1. Nhập vào 1 số, nếu là số chẵn thì in ra "Đây là số chẵn"
        /*
        *  Các bước giải quyết vấn đề:
        *   - B1: Hiểu yêu cầu (vấn đề)
        *   - B2: Phân tích yêu cầu: đửa ra các giải pháp
        *   - B3: So sách các giải pháp (Ưu điểm - Nhược điễm), lựa chọn giải pháp phù hợp
        * */
        // B1: Nhập số nguyên
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập vào số nguyên: ");
        int number = Integer.parseInt(scanner.nextLine());
        // B2: Sử dụng câu lệnh điều kiện khiểm tra số nguyên có phải chẵn --> in ra
        if (number % 2 == 0) {
            System.out.printf("Số nguyên %d là số chẵn\n", number);
        }
        // 2. Nhập vào điểm thi của sinh viên, nếu >=5 in ra là đỗ, <5 trược
        System.out.print("Nhập vào điểm thi của sinh viên: ");
        float score =Float.parseFloat(scanner.nextLine());
        if (score <5) {
            System.out.println("Trượt");
        } else {
            System.out.println("Đỗ");
        }
        /*
        * 3. Nhập vào điểm trung bình của sinh viên và in ra xép loại sinh viên:
        *   - <5: Yếu
        *   - 5<=TB<7: Trung bình
        *   - 7<=TB<8: Khá
        *   - 8<=TB<9: Giỏi
        *   - 9<=TB<10: Xuất sắc
        * */
        System.out.print("Nhập vào điểm trung bình của sinh viên: ");
        float avgScore = Float.parseFloat(scanner.nextLine());
        String rank;
        if (avgScore < 5) {
            rank = "Yếu";
        } else if (avgScore < 7) {
            rank = "Trung bình;";
        } else if (avgScore < 8) {
            rank = "Khá";
        } else if (avgScore < 9) {
            rank = "Giỏi";
        } else {
            rank = "Xuất sắc";
        }
        System.out.printf("Xếp loại %s", rank);
    }
}
