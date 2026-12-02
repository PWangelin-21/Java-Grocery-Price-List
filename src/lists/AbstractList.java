/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  10-09-2026
 * Modified: 11-29-2026
 * Description: This program creates lists of items, and provides ways to add,
 * remove, find, load, save, and print them.
 *****************************************************************************/

package lists;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public abstract class AbstractList {

    // Maximum numbers of items, the column names, and the items in the list.
    public final static int MAX_ITEMS = 100;
    private String[] header;
    private List<AbstractItem> items = new ArrayList<>();

    /**
     * Add a copy of item to this list and return true, or return false if the
     * list is full.
     */
    public boolean addItem(AbstractItem item) {
        // Return false if list is full.
        if (items.size() >= MAX_ITEMS) {
            return false;
        }

        // Throw exception if id is a duplicate.
        if (getItemReference(item.getId()) != null) {
            throw new DuplicateException("The ID that you entered: "
                    + item.getId() + " is already in the list");
        }

        // Add a copy of item to this list and return true.
        items.add(item.copy());
        return true;
    }

    /** Return the item in this list with id id, or null if there is none. */
    protected AbstractItem getItemReference(int id) {
        // Return the first item whose id matches id.
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                return items.get(i);
            }
        }

        return null;
    }

    /**
     * Remove the item with id id from this list and return true, or return
     * false if no item has that id.
     */
    public boolean removeItem(int id) {
        // Find the position of the item whose id matches id, or -1 if none.
        int index = -1;
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).getId() == id) {
                index = i;
                break;
            }
        }

        // Return false if no item has this id.
        if (index == -1) {
            return false;
        }

        // Remove the item from this list and return true.
        items.remove(index);
        return true;
    }

    /**
     * Return the items in this list as a table, with one row for each item.
     */
    public Object[][] getAllItems() {
        // Build a table with one row of values for each item.
        Object[][] items2 = new Object[items.size()][];
        for (int i = 0; i < items.size(); i++) {
            items2[i] = items.get(i).toArray();
        }

        return items2;
    }

    /**
     * Write the column names and the items in this list to the file named
     * fileName, one line each.
     */
    public void saveListToFile(String fileName) throws IOException {
        // Open the file named fileName for writing.
        PrintWriter outFile = new PrintWriter(fileName);
        // Write the column names, separated by commas, on the first line.
        for (int i = 0; i < header.length; i++) {
            outFile.print(header[i]);
            if (i < header.length - 1) {
                outFile.print(",");
            }
        }
        outFile.print("\n");

        // Write each item on its own line, then close the file.
        for (int i = 0; i < items.size(); i++) {
            outFile.print(items.get(i).toString() + "\n");
        }
        outFile.close();
    }

    /**
     * Convert the comma-separated line itemCSV to an item and add it to this
     * list; return true if it was added.
     */
    protected abstract boolean addItem(String itemCSV);

    /**
     * Read the column names and the items from the file named fileName into
     * this list; throw an InvalidFileFormatException if the file is empty.
     */
    public void loadListFromFile(String fileName) 
            throws FileNotFoundException {
        // Prepare to read the file fileName.
        File file = new File(fileName);
        Scanner input = null;
        try {
            input = new Scanner(file);
            if (input.hasNextLine()) {
                // Store the first line as the column names.
                header = input.nextLine().split(",");

                // Add each remaining line to the list, stopping if it is full.
                while (input.hasNextLine()) {
                    totalCheck();
                    addItem(input.nextLine());
                }
            } else {
                throw new InvalidFileFormatException("This file is empty!");
            }
        } finally {
            // Close the file if was opened.
            if (input != null) {
                input.close();
            }
        }
    }

    /** Return a copy of the column names of this list. */
    public String[] getHeader() {
        // Copy the column names so callers cannot change this list's name.
        String[] header2 = new String[header.length];
        for (int i = 0; i < header.length; i++) {
            header2[i] = header[i];
        }

        return header2;
    }

    /** Set the column names of this list to header */
    protected void setHeader(String[] header) {
        this.header = header;
    }

    /** Return the column names and the items of this list, one line each. */
    public String toString() {
        // Build the first line from the column names, separated by commas.
        String output = "";
        for (int i = 0; i < header.length; i++) {
            output += header[i];
            if (i < header.length - 1) {
                output += ",";
            }
        }
        output += "\n";

        // Add each item on its own line after the column names.
        for (int i = 0; i < items.size(); i++) {
            output += items.get(i).toString() + "\n";
        }

        return output;
    }

    /** Throw an ItemNotFoundException if no item in this list has id id. */
    public void idCheck(int id) {
        if (getItemReference(id) == null) {
            throw new ItemNotFoundException("ID: " + id + " Can't be found");
        }
    }

    /** Throw an ListFullException if this list is full. */
    public void totalCheck() {
        if (items.size() >= MAX_ITEMS) {
            throw new ListFullException("Your list is full");
        }
    }

    /** Apply updater to every item in the list. */
    public void updateAll(ListItemUpdater updater) {
        for (AbstractItem item : items) {
            updater.updateItem(item);
        }
    }
}
