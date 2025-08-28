public interface ProductManageInterface {
    public double calculateTotalPrice();
    public void applyDiscount(double percent);
    public void increaseStock(int qty);
    public void decreaseStock(int qty);
    public double calculateTax(double taxRate);
}
