package Bai1;

public class Product {
    double price;

    public Product(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String toString(){
        return "Giá sản phẩm: " + price;
    }

    void displayInfo(){
        System.out.println("Tổng giá trị hàng hóa: ");
        System.out.println("Giá tiền trung bình: ");
        System.out.println("Sản phẩm có giá cao nhất:");
        System.out.println("Sau khi bỏ trùng");
    }
}

//set bỏ trùng
//số mức giá khác nhau
