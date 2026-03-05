import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Bai2 {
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

            int count = 0;
            System.out.println("Số email hợp lệ:");
            for (int i=0; i<email.length(); i++){
                count += totalEmail;
                count++;
            }
            System.out.println("Số email không hợp lệ");
            for(int i=0; i<email.length(); i++){
                count -= totalEmail;
                count--;
            }

            System.out.println("Sắp xếp email theo alphabet: ");
        }

    }
}

//nhập số lượng sản phẩm n
// dùng list để lưu danh sách vuâ nhập


//map, regrex
//map lưu key số nguyên tăng dần từ 1
//value email hợp
//rong, sai dinh dang, khaognr trang du