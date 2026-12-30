package zad25;

public class Product {
    private int id;
    private String name;
    private String category;
    private double price;
    private boolean available = false;
    private static int productCount = 0;

    public Product(int id, String name, String category, double price) {
        if(id > 0){
            this.id = id;
        } else {
            this.id = productCount;
        }

        if(name != null && !name.isBlank()){
            this.name = name;
        } else {
            this.name = "Undefined";
        }

        if(category != null && !category.isBlank()){
            this.category = category;
        } else {
            this.category = "Undefined";
        }

        if(price > 0.0){
            this.price = price;
        } else {
            this.price = 0.0;
        }

        productCount++;
    }

    public Product(String name, String category, double price) {
        this(productCount, name, category, price);
    }

    public Product() {
        this(productCount, "", "", 0.0);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return available;
    }

    public static int getProductCount() {
        return productCount;
    }

    public void setName(String name) {
        if(name != null && !name.isBlank()){
            this.name = name;
        }
    }

    public void setCategory(String category) {
        if(category != null && !category.isBlank()){
            this.category = category;
        }
    }

    public void setPrice(double price) {
        if(price > 0.0){
            this.price = price;
        }
    }

    public void setAvailable(){
        this.available = true;
    }

    public void setNotAvaiable(){
        this.available = false;
    }

    @Override
    public String toString() {
        return "%s: %.2f".formatted(this.name, this.price);
    }
}
