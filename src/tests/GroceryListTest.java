package tests;

import lists.Food;
import lists.FruitDoubler;
import lists.GroceryItem;
import lists.GroceryList;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class GroceryListTest {

    /**
     * This test class validates the functionality of the loadGroceryListFromFile method
     * in the lists.GroceryList class. The method reads a CSV file containing grocery list
     * information and updates the internal state of a lists.GroceryList object accordingly.
     */

    public static void main(String[] args) throws IOException {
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

    /***************************************************
     * Assignment 1 test methods for GroceryList class *
     ***************************************************/


    public static void testLoadGroceryListFromFile_ValidFile() throws IOException {
        // Arrange
        File tempFile = File.createTempFile("groceryList", ".csv");
        String fileContent = """
                ID,Category,Name,Quantity
                1,Fruit,Apple,10
                2,Vegetable,Carrot,5
                """;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(fileContent);
        }
        GroceryList groceryList = new GroceryList();

        // Act
        groceryList.loadListFromFile(tempFile.getAbsolutePath());

        // Assert
        String[] expectedHeader = {"ID", "Category", "Name", "Quantity"};
        check(Arrays.equals(expectedHeader, groceryList.getHeader()));

        Object[][] expectedRows = {
                {1, "Fruit", "Apple", 10},
                {2, "Vegetable", "Carrot", 5}
        };

        check(Arrays.deepEquals(expectedRows, groceryList.getAllItems()));

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testLoadGroceryListFromFile_FileNotFound() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        String nonExistentFileName = "non_existent_file.csv";

        // Act & Assert
        try {
            groceryList.loadListFromFile(nonExistentFileName);
            check(false); // Should not reach here, expect an exception
        } catch (IOException e) {
            // caught exception as expected
        }
    }

    public static void testLoadGroceryListFromFile_LargeNumberOfItems() throws IOException {
        // Arrange
        File tempFile = File.createTempFile("groceryList", ".csv");
        StringBuilder fileContent = new StringBuilder("ID,Category,Name,Quantity\n");
        for (int i = 1; i <= 100; i++) {
            fileContent.append(i).append(",Category").append(i).append(",Item").append(i)
                    .append(",").append(i * 10).append("\n");
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(fileContent.toString());
        }
        GroceryList groceryList = new GroceryList();

        // Act
        groceryList.loadListFromFile(tempFile.getAbsolutePath());

        // Assert
        check(100 == groceryList.getAllItems().length);

        Object[][] allRows = groceryList.getAllItems();
        for (int i = 0; i < 100; i++) {
            check(Arrays.equals(
                    new Object[]{i + 1, "Category" + (i + 1), "Item" + (i + 1), (i + 1) * 10},
                    allRows[i])
            );
        }

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testSaveGroceryListToFile_ValidFile() throws IOException {
        // Arrange
        File tempFile = File.createTempFile("groceryList", ".csv");
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));
        groceryList.addItem(new GroceryItem(2, new Food("Vegetable", "Carrot"), 5));

        // Act
        groceryList.saveListToFile(tempFile.getAbsolutePath());

        // Assert
        String expectedContent = """
                ID,Category,Name,Quantity
                1,Fruit,Apple,10
                2,Vegetable,Carrot,5
                """;
        String actualContent = new String(java.nio.file.Files.readAllBytes(tempFile.toPath()));
        check(expectedContent.equals(actualContent));

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testSaveGroceryListToFile_FileNotFound() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act & Assert
        try {
            groceryList.saveListToFile("non_existent_directory/groceryList.csv");
            check(false); // Should not reach here, expect an exception
        } catch (IOException e) {
            // caught exception as expected
        }
    }

    public static void testAddItem_ValidItem() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        GroceryItem item = new GroceryItem(1, new Food("Fruit", "Apple"), 10);

        // Act
        boolean result = groceryList.addItem(item);

        // Assert
        check(result);
        check(groceryList.getAllItems().length == 1);
        check(groceryList.getAllItems()[0][0].equals(1));
    }

    public static void testRemoveItem_ValidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        boolean result = groceryList.removeItem(1);

        // Assert
        check(result);
        check(groceryList.getAllItems().length == 0);
    }

    public static void testRemoveItem_InvalidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        boolean result = groceryList.removeItem(2); // ID 2 does not exist

        // Assert
        check(!result); // Should not be able to remove non-existing item
    }

    public static void testFindItem_ValidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        GroceryItem foundItem = groceryList.findItem(1);

        // Assert
        check(foundItem != null);
        check(foundItem.getId() == 1);
        check(foundItem.getFood().getName().equals("Apple"));
    }

    public static void testFindItem_InvalidId() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        GroceryItem foundItem = groceryList.findItem(2); // ID 2 does not exist

        // Assert
        check(foundItem == null); // Should return null for non-existing item
    }

    public static void testGetHeader() {
        GroceryList groceryList = new GroceryList();
        String[] expectedHeader = {"ID", "Category", "Name", "Quantity"};
        check(Arrays.equals(expectedHeader, groceryList.getHeader()));
    }

    public static void testGetAllItems() {
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));
        groceryList.addItem(new GroceryItem(2, new Food("Vegetable", "Carrot"), 5));

        Object[][] expectedRows = {
                {1, "Fruit", "Apple", 10},
                {2, "Vegetable", "Carrot", 5}
        };

        check(Arrays.deepEquals(expectedRows, groceryList.getAllItems()));
    }

    public static void testFindItemsNotFound() {
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));
        GroceryItem foundItem = groceryList.findItem(2); // ID 2 does not exist
        check(foundItem == null); // Should return null for non-existing item
    }



    /***************************************************
     * Assignment 2 test methods for GroceryList class *
     ***************************************************/

    public static void testUpdateItem() {
        // Arrange
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 10));

        // Act
        boolean result = groceryList.updateItem(1, "Fruit", "Green Apple", 15);

        // Assert
        check(result);
        GroceryItem updatedItem = groceryList.findItem(1);
        check(updatedItem != null);
        check(updatedItem.getFood().getName().equals("Green Apple"));
        check(updatedItem.getQuantity() == 15);
    }

    public static void testGetAllItemsEncapsulation() {
        // Test that the fields are private and cannot be accessed directly
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 3));

        GroceryItem item;

        // Attempt to modify the food name directly (should not be allowed)
        groceryList.getAllItems()[0][2] = "Banana"; // This should not change the item
        item = groceryList.findItem(1);;
        check(item.getFood().getName().equals("Apple")); // Should still be "Apple"

        // Attempt to modify the food name directly (should not be allowed)
        item.setFood(new Food("Vegetable", "Carrot"));
        item = groceryList.findItem(1);
        check(item.getFood().getName().equals("Apple")); // Should still be "Apple"

        // Attempt to modify the food category directly (should not be allowed)
        item.setFood(new Food("Vegetable", "Carrot"));
        item = groceryList.findItem(1);
        check(item.getFood().getCategory().equals("Fruit")); // Should still be "Fruit"

        // Attempt to modify the food category directly (should not be allowed)
        groceryList.getAllItems()[0][1] = "Bakery"; // This should not change the item
        item = groceryList.findItem(1);
        check(item.getFood().getCategory().equals("Fruit")); // Should still be "Fruit"

    }

    public static void testFindItemEncapsulation() {
        // Test that the findItem method returns a copy of the GroceryItem
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "Apple"), 3));

        GroceryItem item = groceryList.findItem(1);
        check(item != null);
        check(item.getFood().getName().equals("Apple")); // Should still be "Apple"
        check(item.getQuantity() == 3); // Should still be 3

        // Attempt to modify the returned item (should not affect the original)
        item.setFood(new Food("Vegetable", "Carrot"));
        item.setQuantity(5);

        GroceryItem originalItem = groceryList.findItem(1);
        check(originalItem.getFood().getName().equals("Apple")); // Should still be "Apple"
        check(originalItem.getQuantity() == 3); // Should still be 3
    }

    public static void testAddItemEncapsulation() {
        // Test that the addItem method correctly encapsulates the GroceryItem
        GroceryList groceryList = new GroceryList();
        GroceryItem item = new GroceryItem(1, new Food("Fruit", "Apple"), 3);
        groceryList.addItem(item);

        GroceryItem addedItem = groceryList.findItem(1);
        check(addedItem != null); // Item should be added

        // Attempt to modify the food (should not modify the item in the list)
        item.setFood(new Food("Vegetable", "Carrot"));
        check(addedItem.getFood().getName().equals("Apple")); // Should still be "Apple"
        check(addedItem.getFood().getCategory().equals("Fruit")); // Should still be "Fruit"

        // Attempt to modify the quantity directly (should not be allowed)
        item.setQuantity(5);
        check(addedItem.getQuantity() == 3); // Should still be 3
    }

    public static void testGetHeaderEncapsulation() {
        // Test that the header is private and cannot be accessed directly
        GroceryList groceryList = new GroceryList();
        String[] header = groceryList.getHeader();

        // Check that the header has the expected values
        check(header.length == 4);
        check(header[0].equals("ID"));
        check(header[1].equals("Category"));
        check(header[2].equals("Name"));
        check(header[3].equals("Quantity"));

        // Attempt to modify the header directly (should not be allowed)
        header[0] = "New Header"; // This should not change the original header
        String[] originalHeader = groceryList.getHeader();
        check(originalHeader[0].equals("ID")); // Should still be "ID"
    }



    public static void runAllTests() throws IOException {
        testLoadGroceryListFromFile_ValidFile();
        testLoadGroceryListFromFile_FileNotFound();
        testLoadGroceryListFromFile_LargeNumberOfItems();
        testSaveGroceryListToFile_ValidFile();
        testSaveGroceryListToFile_FileNotFound();
        testAddItem_ValidItem();

        testRemoveItem_ValidId();
        testRemoveItem_InvalidId();
        testFindItem_ValidId();
        testFindItem_InvalidId();
        testGetHeader();
        testGetAllItems();
        testFindItemsNotFound();

        testUpdateItem();
        testGetHeaderEncapsulation();
        testGetAllItemsEncapsulation();
        testFindItemEncapsulation();
        testAddItemEncapsulation();

        testFruitDoubler();

        System.out.println("All tests passed for the lists.GroceryList class!");
    }

    public static void testFruitDoubler() {
        GroceryList groceryList = new GroceryList();
        groceryList.addItem(new GroceryItem(1, new Food("Fruit", "apple"), 10));
        groceryList.addItem(new GroceryItem(2, new Food("Vegetable", "Carrot"), 5));

        groceryList.updateAll(new FruitDoubler());

        GroceryItem apple = groceryList.findItem(1);
        GroceryItem carrot = groceryList.findItem(2);

        check(apple.getQuantity() == 20);
        check(carrot.getQuantity() == 5);

    }

}