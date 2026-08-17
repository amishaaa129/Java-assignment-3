package food.main;

import food.model.FoodOrder;
import food.model.PremiumOrder;
import food.model.RegularOrder;
import food.utility.OrderUtility;

public class Main {
    public static void main(String[] args) {
        FoodOrder[] orders = new FoodOrder[6];

        orders[0] = new RegularOrder(101, "Pavani", 500.0);
        orders[1] = new PremiumOrder(102, "Parth", 1200.0);
        orders[2] = new RegularOrder(103, "Aarushi", 350.0);
        orders[3] = new PremiumOrder(104, "Sarika", 2000.0);
        orders[4] = new RegularOrder(105, "Shashank", 750.0);
        orders[5] = new PremiumOrder(106, "Pakhi", 1500.0);
        System.out.println("      ONLINE FOOD DELIVERY SYSTEM       ");
        for (FoodOrder order : orders) {
            if (OrderUtility.validateAmount(order.getAmount()) &&
                    OrderUtility.validateCustomerName(order.getCustomerName())) {
                OrderUtility.generateOrderSummary(order);
            } else {
                System.out.println("Invalid details for Order ID: " + order.getOrderId());
            }
        }

        System.out.println();
        FoodOrder.displayTotalOrders();
    }
}
