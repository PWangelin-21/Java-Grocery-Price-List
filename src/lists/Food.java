/******************************************************************************
* Title: Assignment 5
* Author: Patrick Wangelin
* Created:  10-09-2026
* Modified: 11-30-2026
* Description: This program creates food objects, each with a category and a
 * name. It also has the ability to provide a way to copy a food, retrieve its
 * category or name, and describe it as text.
******************************************************************************/

package lists;

public class Food {
    // Category and name of a food.
    private final String category;
    private final String name;

    /** Constructor: a food with category category and name name. */
    public Food(String category, String name) {
        this.category = category;
        this.name = name;
    }

    /** Constructor: a copy of food. */
    public Food(Food food) {
        this.category = food.category;
        this.name = food.name;
    }

    public String getCategory() {
        return category;
    }

    public String getName() {
        return name;
    }

    /** Return this food's category and name as a comma-separated string. */
    public String toString() {
        return "%s,%s".formatted(category, name);
    }

}
