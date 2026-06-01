public class ProductTypeValidator {
    
    // This method replaces the old Product.checkType() method
    public static String checkType(String name) throws InvalidProductTypeException {
        
        // Check if it's a BottomWear product
        for(BottomWear.BottomWearType type : BottomWear.BottomWearType.values()) {
            if(type.toString().equals(name)) {
                return "bottomWear";
            }
        }
        
        // Check if it's a TopWear product
        for(TopWear.TopWearType type : TopWear.TopWearType.values()) {
            if(type.toString().equals(name)) {
                return "topWear";
            }
        }
        
        // Check if it's a Footwear product (NEW FEATURE)
        for(Footwear.FootwearType type : Footwear.FootwearType.values()) {
            if(type.toString().equals(name)) {
                return "footwear";
            }
        }
        
        // If none match, throw exception
        throw new InvalidProductTypeException("Invalid type: " + name);
    }
    
    // Check if a name is a valid product type (returns true/false, no exception)
    public static boolean isValidType(String name) {
        try {
            checkType(name);
            return true;
        } catch (InvalidProductTypeException e) {
            return false;
        }
    }
}