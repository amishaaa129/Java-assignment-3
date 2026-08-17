package food.utility;

import food.model.FoodOrder;
import food.service.Discountable;

public class OrderUtility {

    public static boolean validateAmount(double amount) {
        return amount > 0;
    }

    public static boolean validateCustomerName(String name) {
        return name != null && !name.trim().isEmpty() && name.matches("^[a-zA-Z\\s]+$");
    }

    public static void generateOrderSummary(FoodOrder order) {
        double discount = 0.0;
        if (order instanceof Discountable) {
            discount = ((Discountable) order).applyDiscount();
        }
        double deliveryCharge = order.calculateDeliveryCharge();
        double finalPayable = order.getAmount() - discount + deliveryCharge;

        System.out.println("\n");
        System.out.println("Restaurant: " + FoodOrder.getRestaurantName());
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer Name: " + order.getCustomerName());
        System.out.println("Order Type: " + order.getClass().getSimpleName());
        System.out.printf("Bill Amount: Rs. %.2f\n", order.getAmount());
        System.out.printf("Discount Applied: Rs. %.2f\n", discount);
        System.out.printf("Delivery Charge: Rs. %.2f\n", deliveryCharge);
        System.out.printf("Final Payable Amount: Rs. %.2f\n", finalPayable);
    }
}
