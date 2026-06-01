public interface Discount {
    double applyDiscount(double originalPrice);
    String getDiscountName();
    String getDiscountDescription();
}