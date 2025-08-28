public class SubCategoryObject {
    public static void main(String[] args) {
        SubCategoryClass sub1 = new SubCategoryClass();

        // Setting values
        sub1.setCategory("Electronics");
        sub1.setSubCategoryId(101);
        sub1.setSubcategoryName("Smartphones");
        sub1.setSubcategoryDesc("Latest Android and iOS smartphones");

        // Display details
        sub1.displayDetails();

        // Update description
        sub1.updateDescription("Includes budget and flagship smartphones");
        sub1.displayDetails();
    }
}
