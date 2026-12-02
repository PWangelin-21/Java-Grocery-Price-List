package tests;

import lists.PriceItem;

public class PriceItemTest {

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


    public static void testToString() {
        PriceItem item = new PriceItem(1, "Fruit", 3);
        String expected = "1,Fruit,3.00";
        check(expected.equals(item.toString()));
    }

    public static void testGetId() {
        PriceItem item = new PriceItem(2, "Vegetable", 4);
        check(item.getId() == 2);
    }

    public static void testGetName() {
        PriceItem item = new PriceItem(3, "Dairy", 5);
        check(item.getName().equals("Dairy"));
    }

    public static void testGetPrice() {
        PriceItem item = new PriceItem(4, "Bakery", 10);
        check(item.getPrice() == 10.0);
    }

    public static void testCopyConstructor() {
        PriceItem originalItem = new PriceItem(5, "Meat", 15);
        PriceItem copiedItem = new PriceItem(originalItem);
        check(copiedItem.getId() == originalItem.getId());
        check(copiedItem.getName().equals(originalItem.getName()));
        check(copiedItem.getPrice() == originalItem.getPrice());
    }

    public static void testToArray() {
        PriceItem item = new PriceItem(6, "Fish", 20);
        Object[] expectedArray = {6, "Fish", 20.0};
        check(java.util.Arrays.equals(expectedArray, item.toArray()));
    }

    /*******************************************************
     * Assignment 2 test methods for the GroceryItem class *
     *******************************************************/


    public static void testSetId() {
        PriceItem item = new PriceItem(1, "Fruit", 3);
        item.setId(10);
        check(item.getId() == 10);
    }

    public static void testSetName() {
        PriceItem item = new PriceItem(2, "Vegetable", 4);
        item.setName("Root Vegetable");
        check(item.getName().equals("Root Vegetable"));
    }

    public static void testSetPrice() {
        PriceItem item = new PriceItem(3, "Dairy", 5);
        item.setPrice(7.5);
        check(item.getPrice() == 7.5);
    }

    public static void runAllTests() {

        testGetId();
        testGetName();
        testGetPrice();
        testToString();
        testCopyConstructor();
        testToArray();
        testSetId();
        testSetName();
        testSetPrice();

        System.out.println("All tests passed for the lists.GroceryItem class!");
    }

}