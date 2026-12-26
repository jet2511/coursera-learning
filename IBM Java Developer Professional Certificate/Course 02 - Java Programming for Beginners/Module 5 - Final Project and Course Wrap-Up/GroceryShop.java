import java.util.Scanner;

/**
 * Console application for a Grocery Shop.
 * Implements all 14 tasks of the Course 02 Final Project:
 * - Item & price arrays, Scanner input, nested infinite loops
 * - Item search, average price calculation, price filtering
 * - Discount calculation and inventory (stock) management
 */
public class GroceryShop {

    /**
     * Task 10: Search for an item in the items array (case-insensitive).
     *
     * @param items      Array of available item names
     * @param targetItem Item name to search for
     * @return Index of the item if found, otherwise -1
     */
    public static int searchItem(String[] items, String targetItem) {
        for (int i = 0; i < items.length; i++) {
            if (items[i].equalsIgnoreCase(targetItem.trim())) {
                return i;
            }
        }
        return -1;
    }

    /**
     * Task 11: Calculate the average price of all items.
     *
     * @param prices Array of item unit prices
     * @return Average price
     */
    public static float calculateAveragePrice(float[] prices) {
        if (prices.length == 0) {
            return 0.0f;
        }
        float sum = 0.0f;
        for (float price : prices) {
            sum += price;
        }
        return sum / prices.length;
    }

    /**
     * Task 12: Filter and display items priced below a specified maximum price.
     *
     * @param items    Array of item names
     * @param prices   Array of item unit prices
     * @param maxPrice Maximum price threshold
     */
    public static void filterItemsBelowPrice(String[] items, float[] prices, float maxPrice) {
        System.out.printf("%n--- Items priced below $%.2f ---%n", maxPrice);
        boolean found = false;
        for (int i = 0; i < items.length; i++) {
            if (prices[i] < maxPrice) {
                System.out.printf("- %-15s : $%.2f%n", items[i], prices[i]);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No items found below this price.");
        }
    }

    /**
     * Task 13: Apply discount on the total bill based on spending tiers.
     * - 10% discount if totalBill >= $50.00
     * - 5% discount if totalBill >= $20.00
     *
     * @param totalBill Original total bill
     * @return Final bill after discount
     */
    public static float applyDiscount(float totalBill) {
        float discountRate = 0.0f;
        if (totalBill >= 50.0f) {
            discountRate = 0.10f;
        } else if (totalBill >= 20.0f) {
            discountRate = 0.05f;
        }

        if (discountRate > 0) {
            float discountAmount = totalBill * discountRate;
            System.out.printf("Discount applied (%.0f%%): -$%.2f%n", discountRate * 100, discountAmount);
            return totalBill - discountAmount;
        }
        return totalBill;
    }

    /**
     * Helper method to display current catalog with prices and stock.
     */
    public static void displayCatalog(String[] items, float[] prices, int[] stock) {
        System.out.println("\n================ GROCERY CATALOG ================");
        System.out.printf("%-15s | %-10s | %-10s%n", "Item", "Unit Price", "In Stock");
        System.out.println("-------------------------------------------------");
        for (int i = 0; i < items.length; i++) {
            System.out.printf("%-15s | $%-9.2f | %-10d%n", items[i], prices[i], stock[i]);
        }
        System.out.println("=================================================");
    }

    public static void main(String[] args) {
        // Task 1: String array of items (minimum 10, maximum 25)
        String[] items = {
            "Apple", "Banana", "Milk", "Bread", "Eggs",
            "Cheese", "Chicken", "Rice", "Pasta", "Tomato",
            "Coffee", "Sugar"
        };

        // Task 2: float array of unit prices corresponding to items
        float[] prices = {
            1.20f, 0.80f, 2.50f, 2.00f, 3.20f,
            4.50f, 6.80f, 3.00f, 1.80f, 1.50f,
            5.50f, 2.20f
        };

        // Task 14: Inventory management array tracking available stock
        int[] stock = {
            30, 40, 20, 25, 18,
            15, 12, 25, 30, 35,
            10, 20
        };

        // Task 3: Import and create a Scanner object
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Java Grocery Shop!");
        System.out.printf("Average item price in store: $%.2f%n", calculateAveragePrice(prices));

        // Task 4: Outer infinite loop (exits on "Exit" ignoring case)
        while (true) {
            displayCatalog(items, prices, stock);
            System.out.println("\nOptions: Press [Enter] to start shopping, type 'Filter' to filter by price, or type 'Exit' to quit.");
            System.out.print("Your choice: ");
            String mainChoice = scanner.nextLine().trim();

            if (mainChoice.equalsIgnoreCase("Exit")) {
                System.out.println("Thank you for visiting the Grocery Shop. Goodbye!");
                break;
            }

            if (mainChoice.equalsIgnoreCase("Filter")) {
                System.out.print("Enter maximum price to filter: ");
                try {
                    float maxPrice = Float.parseFloat(scanner.nextLine().trim());
                    filterItemsBelowPrice(items, prices, maxPrice);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid price entered. Please enter a valid number.");
                }
                continue;
            }

            float totalBill = 0.0f;

            // Task 5: Inner infinite loop for purchases (exits on "Complete" ignoring case)
            while (true) {
                System.out.print("\nEnter item name to buy (or type 'Complete' to finish): ");
                String inputItem = scanner.nextLine().trim();

                if (inputItem.equalsIgnoreCase("Complete")) {
                    break;
                }

                // Task 6 & Task 10: Search for item and get index
                int itemIndex = searchItem(items, inputItem);
                if (itemIndex == -1) {
                    System.out.println("Item not found in catalog. Please try again.");
                    continue;
                }

                String selectedItem = items[itemIndex];
                // Task 7: Get item price based on index position
                float unitPrice = prices[itemIndex];
                int availableStock = stock[itemIndex];

                if (availableStock <= 0) {
                    System.out.println("Sorry, " + selectedItem + " is currently out of stock.");
                    continue;
                }

                // Task 8: Get item quantity and calculate item price
                System.out.printf("Selected: %s ($%.2f each, %d in stock). Enter quantity: ",
                        selectedItem, unitPrice, availableStock);
                int quantity;
                try {
                    quantity = Integer.parseInt(scanner.nextLine().trim());
                    if (quantity <= 0) {
                        System.out.println("Quantity must be greater than 0.");
                        continue;
                    }
                    if (quantity > availableStock) {
                        System.out.printf("Insufficient stock. Only %d available.%n", availableStock);
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid quantity. Please enter a whole number.");
                    continue;
                }

                float itemTotal = unitPrice * quantity;
                totalBill += itemTotal;
                stock[itemIndex] -= quantity; // Update inventory

                System.out.printf("Added %d x %s = $%.2f (Current Bill: $%.2f)%n",
                        quantity, selectedItem, itemTotal, totalBill);
            }

            // Task 9 & Task 13: Print total price with discounts applied
            System.out.println("\n================ RECEIPT ================");
            System.out.printf("Subtotal: $%.2f%n", totalBill);
            float finalBill = applyDiscount(totalBill);
            System.out.printf("Final Total Bill: $%.2f%n", finalBill);
            System.out.println("=========================================");
        }

        scanner.close();
    }
}
