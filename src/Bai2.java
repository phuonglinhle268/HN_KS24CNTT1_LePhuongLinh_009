import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập danh sách email: ");
        String input = sc.nextLine();

        String[] emails = input.split(";");
        Map<Integer, String> checkEmail = new HashMap<>();

        String regex = "^[A-Za-z0-9]+@[A-Za-z0-9.]+$";
        Pattern pattern = Pattern.compile(regex);

        int index = 1;
        int notCorrectEmail = 0;

        for (String email : emails) {
            email = email.trim();
            Matcher matcher = pattern.matcher(email);

            if (matcher.matches()) {
                checkEmail.put(index, email);
                index++;
            } else {
                notCorrectEmail++;
            }
        }
        System.out.print("Tổng số email nhập vào: " + emails.length);
        System.out.print("Số email hợp lệ: " + checkEmail.size());
        System.out.print("Số email không hợp lệ: " + notCorrectEmail);

        System.out.println("Email được sắp xếp theo alphabet:");
        for (Integer key : checkEmail.keySet()) {
            System.out.println(key + " - " + checkEmail.get(key));
        }
    }
}
