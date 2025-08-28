public class ProductManageClass implements ProductManageInterface{
    //Properties
    private String productId;
    private String name;
    private double price;
    private int quantity;

    //Constructor
    public ProductManageClass(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    //Getter & Setter
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


    // Working Methods
    @Override
    public double calculateTotalPrice() {
        return price * quantity;
    }

    @Override
    public void applyDiscount(double percent) {
        if(percent > 0 && percent <= 100){
            price -= (price * percent / 100);
            System.out.println("Discount applied : " + percent + "%");
        } else{
            System.out.println("Invaild discount");
        }
    }

    @Override
    public void increaseStock(int qty) {
        if (qty > 0) {
            quantity += qty;
            System.out.println("Stock increased by " + qty);
        }
    }

    @Override
    public void decreaseStock(int qty) {
        if (qty > 0 && qty <= quantity) {
            quantity -= qty;
            System.out.println("Stock decreased by " + qty);
        } else {
            System.out.println("Not enough stock to decrease!");
        }
    }

    @Override
    public double calculateTax(double taxRate) {
        return (price * quantity * taxRate) / 100;
    }

    //toString Methods

    @Override
    public String toString() {
        return "ProductManageClass{" +
                "productId='" + productId + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", quantity=" + quantity +
                '}';
    }
}
