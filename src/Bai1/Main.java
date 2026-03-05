package Bai1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập số lượng sản phẩm: ");
        int amount = scanner.nextInt();

        List<Integer> productPriceList = new ArrayList<>();
        for (int i =0; i<List.of().size(); i++){
            System.out.println("Nhập giá sản phẩm thứ " + i+1 + ": ");
            scanner.nextLine();
            productPriceList.add(price);

        }
        void amountSum{
            int totalPrice = 0;

            System.out.println("Tổng giá trị hàng hóa: ");
            for (int i=0; i<List.of().size(); i++){
                amount += totalPrice;
                totalPrice++;
            }
        }

        void average{
            if(productPriceList == null){
                System.out.println("Số sản phẩm phải lớn hơn 0");
                return;
            }
            else {
                average = amount / productPriceList.get(price);
            }
        }
        void checkPrice{
            if (price > 1000000){
                System.out.print("Số sản phẩm có giá > 1000000: ");
                checkPrice--;
            }
            else if (price < 100000){
                checkPrice--;
            }
        }
    }
}
//giá tb
//tổng gtri