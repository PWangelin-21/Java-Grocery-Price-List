/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  11-06-2026
 * Modified: 11-30-2026
 * Description: Custom exception that prevents the addition of an item to a
 * list that is already full.
 *****************************************************************************/

package lists;

/** Signal that an item cannot be added because the list is full. */
public class ListFullException extends RuntimeException {

    /** Create an exception with the message "Your chosen list is full!". */
    public ListFullException() {
        super("Your chosen list is full!");
    }

    /** Create an exception with the message message */
    public ListFullException(String message) {
        super(message);
    }
}
