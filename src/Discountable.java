public interface Discountable {
    String getName(); //returns product name
    double getPrice(); //returns original price
    double calculateDiscount(); //calculates discount amount
    double getFinalPrice(); //returns price after discount
}
