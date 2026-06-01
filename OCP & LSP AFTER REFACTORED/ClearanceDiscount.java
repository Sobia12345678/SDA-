public class ClearanceDiscount implements Discount {
    
    private double discountPercentage = 0.50; // 50% off
    
    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice * (1 - discountPercentage);
    }
    
    @Override
    public String getDiscountName() {
        return "CLEARANCE";
    }
    
    @Override
    public String getDiscountDescription() {
        return "🏷️ CLEARANCE SALE - 50% OFF! Everything must go! 🏷️";
    }
}