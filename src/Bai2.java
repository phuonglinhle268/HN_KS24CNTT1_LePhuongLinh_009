import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// bài 2
public class Email {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Nhập chuỗi email: ");
        String email = scanner.nextLine();
        email.split(";");

        boolean check = true;

        email.endsWith("@gmail.com");
        email.compareToIgnoreCase(scanner.nextLine());

        if (email.isEmpty()){
            System.out.println("Chuỗi không hợp lệ");
        } else {
            Map<String, String> listEmail = new HashMap<>();
            int totalEmail=0;
            System.out.println("Tổng số lượng email:");
            for(int i=0; i<email.length(); i++){
                email += totalEmail;
                totalEmail++;
            }

            System.out.println("Số email hợp lệ: ");
            for (int i=0; i<email.length(); i++){
                listEmail.entrySet();
            }

        }

    }
}
