public class WinterDiscount implements Discount {
    
    private double discountPercentage = 0.30; // 30% off
    
    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice * (1 - discountPercentage);
    }
    
    @Override
    public String getDiscountName() {
        return "WINTER_SALE";
    }
    
    @Override
    public String getDiscountDescription() {
        return "❄️ Winter Sale - 30% OFF on all items! ❄️";
    }
}