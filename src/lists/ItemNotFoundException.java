/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  11-06-2026
 * Modified: 11-30-2026
 * Description: Custom exception created to prevent
 * a request for an ID that is not within the list
 *****************************************************************************/

package lists;

/** Signal that no item in the list has that requested id. */
public class ItemNotFoundException extends RuntimeException {

    /**
     * Create an exception with the message "No item with that ID was found!".
     */
    public ItemNotFoundException() {
        super("No item with that ID was found!");
    }

    /** Create an exception with the message message. */
    public ItemNotFoundException(String message) {
        super(message);
    }
}
