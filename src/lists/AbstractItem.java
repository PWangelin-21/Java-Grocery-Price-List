/******************************************************************************
* Title: Assignment 5
* Author: Patrick Wangelin
* Created:  10-09-2026
* Modified: 11-30-2026
* Description:Shared part of every list item. Stores the id and requires each
* item type to copy itself turning itself into a row of values.
******************************************************************************/

package lists;

public abstract class AbstractItem {

    // Id of this item
    private int id;

    public AbstractItem(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // each item builds its own copy
    public abstract AbstractItem copy();

    // each item builds its own row of values
    public abstract Object[] toArray();

}
