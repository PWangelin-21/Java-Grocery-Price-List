/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  11-23-2026
 * Modified: 11-30-2026
 * Description: This program defines an action that can be applied to one item
 * of a list.
 *****************************************************************************/

package lists;

/** Define an action that can be applied to one item of a list. */
public interface ListItemUpdater {

    /** Change item in place; each implementing class decides how. */
    void updateItem(AbstractItem item);
}
