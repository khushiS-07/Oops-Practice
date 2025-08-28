public class SubCategoryClass {
    private String category;
    private int subCategoryId;
    private String subcategoryName;
    private String subcategoryDesc;

    //Getter And Setter

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getSubCategoryId() {
        return subCategoryId;
    }

    public void setSubCategoryId(int subCategoryId) {
        this.subCategoryId = subCategoryId;
    }

    public String getSubcategoryName() {
        return subcategoryName;
    }

    public void setSubcategoryName(String subcategoryName) {
        this.subcategoryName = subcategoryName;
    }

    public String getSubcategoryDesc() {
        return subcategoryDesc;
    }

    public void setSubcategoryDesc(String subcategoryDesc) {
        this.subcategoryDesc = subcategoryDesc;
    }

    public void displayDetails() {
        System.out.println("Category: " + category);
        System.out.println("SubCategory ID: " + subCategoryId);
        System.out.println("SubCategory Name: " + subcategoryName);
        System.out.println("Description: " + subcategoryDesc);
        System.out.println("----------------------------------");
    }

    // 2. Update description
    public void updateDescription(String newDesc) {
        this.subcategoryDesc = newDesc;
        System.out.println("Description updated successfully!");
    }

}
