package tests;

import lists.PriceDoubler;
import lists.PriceItem;
import lists.PriceList;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;

public class PriceListTest {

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


    public static void testLoadPriceListFromFile_ValidFile() throws IOException {
        // Arrange
        File tempFile = File.createTempFile("priceList", ".csv");
        String fileContent = "ID,Name,Price\n" +
                "1,Apple,1.00\n" +
                "2,Carrot,0.50\n";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(fileContent);
        }
        PriceList priceList = new PriceList();

        // Act
        priceList.loadListFromFile(tempFile.getAbsolutePath());

        // Assert
        check(2 == priceList.getAllItems().length);

        Object[][] allRows = priceList.getAllItems();
        check(Arrays.equals(new Object[]{1, "Apple", 1.00}, allRows[0]));
        check(Arrays.equals(new Object[]{2, "Carrot", 0.50}, allRows[1]));

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testLoadPriceListFromFile_FileNotFound() {
        // Arrange
        PriceList priceList = new PriceList();

        // Act & Assert
        try {
            priceList.loadListFromFile("non_existent_file.csv");
            check(false); // Should not reach here, expect an exception
        } catch (IOException e) {
            // caught exception as expected
        }
    }

    public static void testLoadPriceListFromFile_LargeNumberOfItems() throws IOException {
        // Arrange
        final int MAX_ITEMS = 100;
        File tempFile = File.createTempFile("priceListLarge", ".csv");
        StringBuilder fileContent = new StringBuilder("ID,Name,Price\n");
        for (int i = 1; i <= MAX_ITEMS; i++) {
            fileContent.append(i).append(",Item").append(i).append(",").append(i * 0.1).append("\n");
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(fileContent.toString());
        }
        PriceList priceList = new PriceList();

        // Act
        priceList.loadListFromFile(tempFile.getAbsolutePath());

        // Assert
        check(priceList.getAllItems().length == MAX_ITEMS);

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testSavePriceListToFile_ValidFile() throws IOException {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));
        priceList.addItem(new PriceItem(2, "Carrot", 0.50));

        File tempFile = File.createTempFile("priceListSave", ".csv");

        // Act
        priceList.saveListToFile(tempFile.getAbsolutePath());

        // Assert
        check(tempFile.exists());
        check(tempFile.length() > 0);

        // Clean up
        if (!tempFile.delete())
            System.err.println("Failed to delete temporary file: " + tempFile.getAbsolutePath());
    }

    public static void testSavePriceListToFile_FileNotFound() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        // Act & Assert
        try {
            priceList.saveListToFile("non_existent_directory/priceList.csv");
            check(false); // Should not reach here, expect an exception
        } catch (IOException e) {
            // caught exception as expected
        }
    }

    public static void testAddItem_ValidItem() {
        // Arrange
        PriceList priceList = new PriceList();
        PriceItem item = new PriceItem(1, "Apple", 1.00);

        // Act
        boolean result = priceList.addItem(item);

        // Assert
        check(result);
        check(priceList.getAllItems().length == 1);
        Object[][] allRows = priceList.getAllItems();
        check(Arrays.equals(new Object[]{1, "Apple", 1.00}, allRows[0]));
    }

    public static void testRemoveItem_ValidId() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));
        priceList.addItem(new PriceItem(2, "Carrot", 0.50));

        // Act
        boolean result = priceList.removeItem(1); // Remove item with ID 1

        // Assert
        check(result);
        check(priceList.getAllItems().length == 1);
        Object[][] allRows = priceList.getAllItems();
        check(Arrays.equals(new Object[]{2, "Carrot", 0.50}, allRows[0]));
    }

    public static void testRemoveItem_InvalidId() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        // Act
        boolean result = priceList.removeItem(2); // Attempt to remove item with ID 2 which does not exist

        // Assert
        check(!result); // Should return false for non-existing item
        check(priceList.getAllItems().length == 1); // Should still have the original item
    }

    public static void testFindItem_ValidId() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        // Act
        PriceItem foundItem = priceList.findItem(1); // Find item with ID 1

        // Assert
        check(foundItem != null);
        check(foundItem.getId() == 1);
        check(foundItem.getName().equals("Apple"));
        check(foundItem.getPrice() == 1.00);
    }

    public static void testFindItem_InvalidId() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        // Act
        PriceItem foundItem = priceList.findItem(2); // Attempt to find item with ID 2 which does not exist

        // Assert
        check(foundItem == null); // Should return null for non-existing item
    }

    public static void testGetHeader() {
        // Arrange
        PriceList priceList = new PriceList();

        // Act
        String[] header = priceList.getHeader();

        // Assert
        check(header.length == 3); // Should have 3 columns: ID, Name, Price
        check(header[0].equals("ID"));
        check(header[1].equals("Name"));
        check(header[2].equals("Price"));
    }

    public static void testGetAllItems() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));
        priceList.addItem(new PriceItem(2, "Carrot", 0.50));

        // Act
        Object[][] allItems = priceList.getAllItems();

        // Assert
        check(allItems.length == 2); // Should have 2 items
        check(Arrays.equals(new Object[]{1, "Apple", 1.00}, allItems[0]));
        check(Arrays.equals(new Object[]{2, "Carrot", 0.50}, allItems[1]));
    }

    public static void testFindItemNotFound() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        // Act
        PriceItem foundItem = priceList.findItem(2); // Attempt to find item with ID 2 which does not exist

        // Assert
        check(foundItem == null); // Should return null for non-existing item
    }

    public static void testUpdateItem() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        // Act
        boolean result = priceList.updateItem(1, "Banana", 0.75); // Update item with ID 1

        // Assert
        check(result);
        PriceItem updatedItem = priceList.findItem(1);
        check(updatedItem != null);
        check(updatedItem.getName().equals("Banana"));
        check(updatedItem.getPrice() == 0.75);
    }

    public static void testGetAllItemsEncapsulation() {
        // Test that the fields are private and cannot be accessed directly
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        PriceItem item;

        // Attempt to modify the name directly (should not be allowed)
        priceList.getAllItems()[0][1] = "Banana"; // This should not change the item
        item = priceList.findItem(1);
        check(item.getName().equals("Apple")); // Should still be "Apple"

        // Attempt to modify the price directly (should not be allowed)
        item.setPrice(2.00);
        item = priceList.findItem(1);
        check(item.getPrice() == 1.00); // Should still be 1.00

        // Attempt to modify the ID directly (should not be allowed)
        item.setId(2);
        item = priceList.findItem(1);
        check(item.getId() == 1); // Should still be 1

    }

    public static void testFindItemEncapsulation() {
        // Test that the findItem method returns a copy of the PriceItem
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.00));

        PriceItem item = priceList.findItem(1);
        check(item != null);
        check(item.getName().equals("Apple")); // Should still be "Apple"
        check(item.getPrice() == 1.00); // Should still be 1.00

        // Attempt to modify the returned item (should not affect the original)
        item.setName("Banana");
        item.setPrice(0.75);
        item = priceList.findItem(1);
        check(item.getName().equals("Apple")); // Should still be "Apple"
        check(item.getPrice() == 1.00); // Should still be 1.00
    }

    public static void testAddItemEncapsulation() {
        // Test that the addItem method works correctly and encapsulation is maintained
        PriceList priceList = new PriceList();
        PriceItem item = new PriceItem(1, "Apple", 1.00);

        // Attempt to add an item
        boolean result = priceList.addItem(item);
        check(result); // Should return true

        // Check that the item was added correctly
        Object[][] allItems = priceList.getAllItems();
        check(allItems.length == 1);
        check(Arrays.equals(new Object[]{1, "Apple", 1.00}, allItems[0]));

        // Attempt to modify the item directly (should not be allowed)
        allItems[0][1] = "Banana"; // This should not change the original item
        PriceItem foundItem = priceList.findItem(1);
        check(foundItem.getName().equals("Apple")); // Should still be "Apple"
    }

    public static void testGetHeaderEncapsulation() {
        // Test that the getHeader method returns a copy of the header
        PriceList priceList = new PriceList();
        String[] header = priceList.getHeader();

        // Attempt to modify the header directly (should not be allowed)
        header[0] = "New Header"; // This should not change the original header
        String[] originalHeader = priceList.getHeader();
        check(originalHeader[0].equals("ID")); // Should still be "ID"
        check(originalHeader[1].equals("Name")); // Should still be "Name"
        check(originalHeader[2].equals("Price")); // Should still be "Price"
    }

    public static void testPriceListDoubler() {
        // Arrange
        PriceList priceList = new PriceList();
        priceList.addItem(new PriceItem(1, "Apple", 1.99));
        priceList.addItem(new PriceItem(2, "Carrot", 1.20));
        PriceDoubler pd = new PriceDoubler();

        // Act
        priceList.updateAll(pd);

        // Assert
        PriceItem item1 = (PriceItem) priceList.findItem(1);
        PriceItem item2 = (PriceItem) priceList.findItem(2);

        check(item1.getPrice() == 3.98); // 1.99 * 2
        check(item2.getPrice() == 2.40); // 1.20 * 2
    }


    public static void runAllTests() throws IOException {
        testLoadPriceListFromFile_ValidFile();
        testLoadPriceListFromFile_FileNotFound();
        testLoadPriceListFromFile_LargeNumberOfItems();
        testSavePriceListToFile_ValidFile();
        testSavePriceListToFile_FileNotFound();
        testAddItem_ValidItem();

        testRemoveItem_ValidId();
        testRemoveItem_InvalidId();
        testFindItem_ValidId();
        testFindItem_InvalidId();
        testGetHeader();
        testGetAllItems();
        testFindItemNotFound();

        testUpdateItem();
        testGetHeaderEncapsulation();
        testGetAllItemsEncapsulation();
        testFindItemEncapsulation();
        testAddItemEncapsulation();

        testPriceListDoubler();

        System.out.println("All tests passed for the lists.PriceList class!");
    }


}