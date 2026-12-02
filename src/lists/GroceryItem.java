/******************************************************************************
* Title: Assignment 5
* Author: Patrick Wangelin
* Created:  10-09-2026
* Modified: 11-30-2026
* Description: Stores food and quantity while getting the id from AbstractItem
******************************************************************************/

package lists;

/** Store the food and quantity of one item in a grocery list. */
public class GroceryItem extends AbstractItem {
    // The food and quantity of this grocery item
    private Food food;
    private int quantity;

    /**
     * Constructor: a grocery item with id id, food food, 
     * and quantity quantity.
     */
    public GroceryItem(int id, Food food, int quantity) {
        super(id);
        this.food = food;
        this.quantity = quantity;
    }

    /** Constructor: a copy of groceryItem. */
    public GroceryItem(GroceryItem groceryItem) {
        super(groceryItem.getId());
        this.food = new Food(groceryItem.food);
        this.quantity = groceryItem.quantity;
    }

    /** Set the food of this item to a copy of food. */
    public void setFood(Food food) {
        // creates a new Food object copying the existing information
        this.food = new Food(food);
    }

    public Food getFood() {
        return food;
    }

    /** Set this item's quantity to a new value. */
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    /** Return this item's id, category, name, and quantity as an array. */
    public Object[] toArray() {
        return new Object[] { getId(), food.getCategory(), food.getName(),
                quantity };
    }

    /** Return a copy of this grocery item. */
    public GroceryItem copy() {
        return new GroceryItem(this);
    }

    /**
     * Return this item's id, category, name, and quantity as a comma-separated
     * string.
     */
    public String toString() {
        return "%d,%s,%s,%d".formatted(getId(), food.getCategory(),
                food.getName(), quantity);
    }
}
