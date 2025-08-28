public class ProductManageObj {
    public static void main(String[] args) {
        ProductManageInterface p = new ProductManageClass("1",
                "Milk", 25, 1);
        System.out.println(p.calculateTotalPrice());
        p.applyDiscount(12);
        System.out.println(p.calculateTax(45));
        p.decreaseStock(5);
    }
}





