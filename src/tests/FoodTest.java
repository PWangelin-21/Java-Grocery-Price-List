package tests;

import lists.Food;

public class FoodTest {

    /**
     * Test class for the lists.Food class, focusing on the `getCategory` method.
     * The `getCategory` method is expected to return the category of the food item,
     * which is assigned during the construction of the lists.Food object.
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
     * Assignment 1 test methods for the Food class        *
     *******************************************************/


    public static void testGetCategoryWithValidCategory() {
        // Test when a valid category is provided
        Food food = new Food("Fruit", "Apple");
        check("Fruit".equals(food.getCategory()));
    }

    public static void testGetNameWithValidName() {
        // Test when a valid name is provided
        Food food = new Food("Fruit", "Apple");
        check("Apple".equals(food.getName()));
    }

    public static void testToStringWithValidCategoryAndName() {
        // Test the toString method with a valid category and name
        Food food = new Food("Fruit", "Apple");
        check("Fruit,Apple".equals(food.toString()));
    }

    public static void testCopyConstructor() {
        // Test the copy constructor to ensure it copies category and name correctly
        Food originalFood = new Food("Dairy", "Milk");
        Food copiedFood = new Food(originalFood);
        check("Dairy".equals(copiedFood.getCategory()));
        check("Milk".equals(copiedFood.getName()));
    }

    public static void runAllTests() {
        testGetCategoryWithValidCategory();
        testGetNameWithValidName();
        testToStringWithValidCategoryAndName();
        testCopyConstructor();
        System.out.println("All tests passed for the lists.Food class!");
    }
}
