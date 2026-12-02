/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  11-23-2026
 * Modified: 11-30-2026
 * Description: This program will double the quantity of item that is a fruit.
 *****************************************************************************/

package lists;

/** Double the quantity of each grocery item that is a fruit. */
public class FruitDoubler implements ListItemUpdater {

    /**
     * Double the quantity of the item if it is a grocery item whose food
     * category is a fruit otherwise it is left unchanged.
     */
    @Override
    public void updateItem(AbstractItem item) {
        if (item instanceof GroceryItem groceryItem) {
            if (groceryItem.getFood().getCategory().equals("Fruit")) {
                groceryItem.setQuantity(groceryItem.getQuantity() * 2);
            }
        }
    }
}
