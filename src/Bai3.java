import java.util.Scanner;
import java.util.Stack;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập biểu thức (nhập chuỗi): ");
        String s = sc.nextLine();

        int result = 0;
        int num = 0;
        char doMath = '+';

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                num = num + c;
            }
            if (c == '+' || c == '-' || i == s.length() - 1) {
                if (doMath == '+')
                    result += num;
                else
                    result -= num;

                doMath = c;
            }
        }
        System.out.println("Giá trị của biểu thức: " + result);
    }
}
