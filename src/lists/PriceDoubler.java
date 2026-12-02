/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  11-23-2026
 * Modified: 11-30-2026
 * Description: This program will double the price of each PriceItem it is
 * applied to.
 *****************************************************************************/

package lists;

/** Double the price of each PriceItem that it is applied to. */
public class PriceDoubler implements ListItemUpdater {
    /**
     * Double the price of item if it is a PriceItem; otherwise print a message
     * and leave it unchanged.
     */
    @Override
    public void updateItem(AbstractItem item) {
        if (item instanceof PriceItem priceItem) {
            priceItem.setPrice(priceItem.getPrice() * 2);
        } else {
            System.out.println(
                    "Item is not a PriceListItem. Cannot double price.");
        }
    }
}
