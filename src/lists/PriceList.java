/******************************************************************************
* Title: Assignment 5
* Author: Patrick Wangelin
* Created:  10-09-2026
* Modified: 11-30-2026
* Description: list of price items with columns consisting of id, name, 
* and price. It adds updates and finds price items
******************************************************************************/

package lists;

/** Store PriceItem objects with the columns id, name, and price. */
public class PriceList extends AbstractList {

    /** Create an empty list with the columns id, name, and price */
    public PriceList() {
        setHeader(new String[] { "ID", "Name", "Price" });
    }

    /**
     * Add a new PriceItem with the given values to this list and return true,
     * or return false if the list is full. 
     * Throw a DuplicateException if the id is already in use.
     */
    public boolean addItem(int id, String name, double price) {
        return addItem(new PriceItem(id, name, price));
    }

    /**
     * Convert the comma-separated line in the itemCSV to a PriceItem and 
     * add it to this list return true if it was added.
     */
    protected boolean addItem(String itemCSV) {
        String[] split = itemCSV.trim().split("\\s*,\\s*");
        int id = Integer.parseInt(split[0]);
        String name = split[1];
        double price = Double.parseDouble(split[2]);
        return addItem(new PriceItem(id, name, price));
    }

    /**
     * Change the name and price of the item with id id and return true, or
     * return false if no item in this list has that id.
     */
    public boolean updateItem(int id, String name, double price) {
        // Find the item with id id, or return false if there is none.
        PriceItem item = (PriceItem) getItemReference(id);
        if (item == null) {
            return false;
        }
        // Change the name and price of the item in this list.
        item.setName(name);
        item.setPrice(price);

        return true;
    }

    /** Return a copy of the item with id id, or null if there is none. */
    public PriceItem findItem(int id) {
        // Find the item with id id, or return null if there is none.
        PriceItem item = (PriceItem) getItemReference(id);
        if (item == null) {
            return null;
        }
        // Return a copy so callers cannot change the item in this list.
        return item.copy();
    }
}
