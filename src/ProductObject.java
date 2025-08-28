public class ProductObject {
    public static void main(String[] args) {
        ProductClass prod = new ProductClass();

        prod.setProductId(1);
        System.out.println(prod.getProductId());

        prod.setProductName("Shampoo");
        System.out.println(prod.getProductName());

        prod.setProductDesc("Best For HairFall Problem.....");
        System.out.println(prod.getProductDesc());

        prod.setProductPrice(400);
        System.out.println(prod.getProductPrice());

        System.out.println("------------------------------------------");

        prod.setProductId(2);
        System.out.println(prod.getProductId());

        prod.setProductName("Conditioner");
        System.out.println(prod.getProductName());

        prod.setProductDesc("Best For HairFall Problem and reduce frizziness....");
        System.out.println(prod.getProductDesc());

        prod.setProductPrice(200);
        System.out.println(prod.getProductPrice());

    }
}
