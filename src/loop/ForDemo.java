package loop;

public class ForDemo {
    public static void main(String[] args) {
        // Tính và in ra tổng 20 số nguyên đầu từ 1
        /*
        * Kỹ thuật tính tổng
        * */
        int sum = 0;
        for (int i=1; i<=20; i++) {
            sum += 1;
        }
        System.out.println("Tổng 20 số đầu tiên là: " + sum);
        //
    }
}
