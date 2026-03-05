import java.util.*;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập số lượng sản phẩm: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Lỗi: Số sản phẩm phải > 0");
            return;
        }

        List<Double> prices = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.print("Nhập giá sản phẩm thứ " + (i + 1) + ": ");
            double price = sc.nextDouble();
            prices.add(price);
        }

        double sum = 0;
        int highPrice = 0;
        int lowPrice = 0;

        for (double price : prices) {
            sum += price;
            if (price > 1000000) {
                highPrice++;
            }

            if (price < 100000) {
                lowPrice++;
            }
        }

        double average = sum / n;

        Set<Double> doublePrice = new HashSet<>(prices);

        System.out.println("===== KẾT QUẢ =====");
        System.out.print("Tổng giá trị hàng hóa: " + sum);
        System.out.print("Giá trung bình: " + average);

        System.out.print("Số sản phẩm có giá > 1.000.000: " + highPrice);
        System.out.print("Số sản phẩm có giá < 100.000: " + lowPrice);

        System.out.println("Danh sách giá sau khi loại bỏ trùng:");
        for (double p : doublePrice) {
            System.out.println(p);
        }
        System.out.print("Số mức giá khác nhau: " + doublePrice.size());
    }
}
