/******************************************************************************
* Title: Assignment 5
* Author: Patrick Wangelin
* 
* Created:  10-09-2026
* Modified: 11-30-2026
* Description:Item in price list storing a name and price getting the id from
* AbstractItem
******************************************************************************/

package lists;

/** Store the id, name, and price of one item in a price list. */
public class PriceItem extends AbstractItem {
    // The name and price of this item.
    private String name;
    private double price;

    /** Create a price item with id id, name name, and price price. */
    public PriceItem(int id, String name, double price) {
        super(id);
        this.name = name;
        this.price = price;
    }

    /** Create an item with the same id, name and price as priceItem. */
    public PriceItem(PriceItem priceItem) {
        super(priceItem.getId());
        this.name = priceItem.name;
        this.price = priceItem.price;

    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /** Return a new item with the same id, name and price as this item. */
    public PriceItem copy() {
        return new PriceItem(this);
    }

    /** Return the id, name, and price of this item in an Object array. */
    public Object[] toArray() {
        return new Object[] { getId(), name, price };
    }

    /**
     * Return the id, name, and price as a comma-separated line with the price
     * rounded to two decimal places.
     */
    public String toString() {
        return "%d,%s,%.2f".formatted(getId(), name, price);

    }

}
