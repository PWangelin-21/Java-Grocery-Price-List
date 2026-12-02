/******************************************************************************
* Title: Assignment 5
* Author: Patrick Wangelin
* Created:  10-09-2026
* Modified: 11-30-2026
* Description: This program stores a list of grocery items with the columns
 * id, category, name, and quantity.
 * Also adds, updates, and finds grocery items.
******************************************************************************/

package lists;

/**
 * Store GroceryItem objects with the columns id, category, name, and quantity.
 */
public class GroceryList extends AbstractList {

    /**
     * Create an empty list with the columns id, category, name, and quantity.
     */
    public GroceryList() {
        setHeader(new String[] { "ID", "Category", "Name", "Quantity" });
    }

    /**
     * Change the food and quantity of the item with id id and return true or
     * false if no item in this list has that id.
     */
    public boolean updateItem(int id, String category, String name,
            int quantity) {
        // Find the item with id id, or return false if there is none.
        GroceryItem item = (GroceryItem) getItemReference(id);
        if (item == null) {
            return false;
        }
        // Replace the food with a new one and change the quantity.
        item.setFood(new Food(category, name));
        item.setQuantity(quantity);

        return true;
    }

    /**
     * Add a new item with the given values to this list and return true. 
     * Return false if the list is full, throw a DuplicateException 
     * if the id is already in use.
     */
    public boolean addItem(
            int id, String category, String name, int quantity) {
        // Build a food and item from the given values.
        Food food = new Food(category, name);
        GroceryItem item = new GroceryItem(id, food, quantity);

        return addItem(item);
    }

    /**
     * Convert the comma-separated line itemCSV to a GroceryItem and add it to
     * this list return true if it was added
     */
    protected boolean addItem(String itemCSV) {
        // Split the line into four values.
        String[] split = itemCSV.trim().split("\\s*,\\s*");

        // Convert the id and quantity from text to numbers.
        int id = Integer.parseInt(split[0]);
        String category = split[1];
        String name = split[2];
        int quantity = Integer.parseInt(split[3]);

        // Add a new item built from the four values.
        return addItem(id, category, name, quantity);
    }

    /** Return a copy of the item with id id, or null if there is none. */
    public GroceryItem findItem(int id) {
        // Find the item with id id, or return null if there is none.
        GroceryItem item = (GroceryItem) getItemReference(id);
        if (item == null) {
            return null;
        }

        // Return a copy so callers cannot change the item in this list.
        return item.copy();
    }
}
