/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  11-06-2026
 * Modified: 11-30-2026
 * Description: Custom exception created to prevent against invalid file
 * format issues
 *****************************************************************************/

package lists;

/** Signal that a file does not have the expected format. */
public class InvalidFileFormatException extends RuntimeException {

    /** Create an exception with the message "Invalid file format!". */
    public InvalidFileFormatException() {
        super("Invalid file format!");
    }

    /** Create an exception with the message message. */
    public InvalidFileFormatException(String message) {
        super(message);
    }
}
