package tests;

import lists.Food;
import lists.GroceryItem;

public class GroceryItemTest {

    /**
     * The lists.GroceryItem class represents an item in a grocery inventory.
     * It contains information such as unique id, the food item, and the quantity of the item.
     * The toString method returns a formatted string representation of the object.
     * Format: "{id},{food},{quantity}"
     */


    public static void main(String[] args) {
        runAllTests();
    }

    /**
     * A simple assertion method to check conditions in tests.
     * Throws an AssertionError if the condition is false.
     *
     * @param condition the condition to check
     */
    public static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Test failed");
        }
    }

    /*******************************************************
     * Assignment 1 test methods for the GroceryItem class *
     *******************************************************/


    public static void testToString() {
        Food food = new Food("Fruit", "Apple");
        GroceryItem item = new GroceryItem(1, food, 3);
        String expected = "1,Fruit,Apple,3";
        check(expected.equals(item.toString()));
    }

    public static void testGetId() {
        Food food = new Food("Banana", "Fruit");
        GroceryItem item = new GroceryItem(2, food, 4);
        check(item.getId() == 2);
    }

    public static void testGetFood() {
        Food food = new Food("Fruit", "Orange");
        GroceryItem item = new GroceryItem(4, food, 6);
        check(item.getFood().getName().equals("Orange"));
        check(item.getFood().getCategory().equals("Fruit"));
    }

    public static void testGetQuantity() {
        Food food = new Food("Bakery", "Bread");
        GroceryItem item = new GroceryItem(5, food, 10);
        check(item.getQuantity() == 10);
    }

    public static void testCopyConstructor() {
        Food food = new Food("Dairy", "Milk");
        GroceryItem originalItem = new GroceryItem(3, food, 2);
        GroceryItem copiedItem = new GroceryItem(originalItem);
        check(copiedItem.getId() == originalItem.getId());
        check(copiedItem.getFood().getName().equals(originalItem.getFood().getName()));
        check(copiedItem.getQuantity() == originalItem.getQuantity());
    }

    public static void testToArray() {
        Food food = new Food("Vegetable", "Carrot");
        GroceryItem item = new GroceryItem(6, food, 8);
        Object[] expectedArray = {6, "Vegetable", "Carrot", 8};
        check(java.util.Arrays.equals(expectedArray, item.toArray()));
    }

    /*******************************************************
     * Assignment 2 test methods for the GroceryItem class *
     *******************************************************/


    public static void testSetId() {
        Food food = new Food("Vegetable", "Carrot");
        GroceryItem item = new GroceryItem(1, food, 5);
        item.setId(10);
        check(item.getId() == 10);
    }

    public static void testSetFood() {
        Food food1 = new Food("Fruit", "Apple");
        Food food2 = new Food("Vegetable", "Carrot");
        GroceryItem item = new GroceryItem(1, food1, 5);
        item.setFood(food2);
        check(item.getFood().getName().equals("Carrot"));
        check(item.getFood().getCategory().equals("Vegetable"));
    }

    public static void testSetQuantity() {
        Food food = new Food("Dairy", "Milk");
        GroceryItem item = new GroceryItem(1, food, 5);
        item.setQuantity(10);
        check(item.getQuantity() == 10);
    }

    public static void runAllTests() {

        testGetId();
        testGetFood();
        testGetQuantity();
        testToString();
        testCopyConstructor();
        testToArray();

        testSetId();
        testSetFood();
        testSetQuantity();

        System.out.println("All tests passed for the lists.GroceryItem class!");
    }

}