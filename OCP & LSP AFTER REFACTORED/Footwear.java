import java.util.ArrayList;

public class Footwear extends Product {
    
    // Specific types for Footwear
    public enum FootwearType {
        SNEAKERS, BOOTS, SANDALS, FLIPFLOPS, LOAFERS, HEELS, RUNNING, CASUAL
    }
    
    // Constructor with quantity
    public Footwear(String name, String size, String color, int quantity, int price) {
        this.name = name;
        this.size = size;
        this.color = color;
        this.quantity = quantity;
        this.price = price;
    }
    
    // Constructor without quantity (quantity = 0)
    public Footwear(String name, String size, String color, int price) {
        this.name = name;
        this.size = size;
        this.color = color;
        this.price = price;
        this.quantity = 0;
    }
    
    @Override
    public String getType() {
        return "footwear";  // This identifies the product category
    }
    
    // Utility method to get all footwear types
    public static ArrayList<String> getFootwearTypes() {
        ArrayList<String> footwearTypes = new ArrayList<>();
        for (FootwearType type : FootwearType.values()) {
            footwearTypes.add(type.toString());
        }
        return footwearTypes;
    }
}