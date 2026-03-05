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
}
