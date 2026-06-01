public class SummerDiscount implements Discount {
    
    private double discountPercentage = 0.20; // 20% off
    
    @Override
    public double applyDiscount(double originalPrice) {
        return originalPrice * (1 - discountPercentage);
    }
    
    @Override
    public String getDiscountName() {
        return "SUMMER_SALE";
    }
    
    @Override
    public String getDiscountDescription() {
        return "☀️ Summer Sale - 20% OFF on all items! ☀️";
    }
}