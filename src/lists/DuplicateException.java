/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  11-06-2026
 * Modified: 11-30-2026
 * Description: Custom exception created to help prevent against duplication
 *****************************************************************************/

package lists;

/** Signal that an item with this id is already in the list. */
public class DuplicateException extends RuntimeException {

    /**
     * Create an exception with the message "An item with that ID already
     * exists!".
     */
    public DuplicateException() {
        super("An item with that ID already exists!");
    }

    /** Create an exception with the message message. */
    public DuplicateException(String message) {
        super(message);
    }
}
