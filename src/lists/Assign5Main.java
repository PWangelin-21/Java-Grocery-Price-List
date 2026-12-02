/******************************************************************************
 * Title: Assignment 5
 * Author: Patrick Wangelin
 * Created:  [original creation dependent on the professors date of creation]
 * Modified: 11-09-2026
 * Description: Interactive grocery list and price list builder. This code is
 * based off of Assign1Main and modified to fit the requirements of Assignment
 * 4
 *****************************************************************************/
package lists;

import javax.swing.*;
import java.io.IOException;
import java.io.FileNotFoundException;

public class Assign5Main {
    private static final int LOAD = 1, SAVE = 2, ADD = 3, REMOVE = 4,
            FIND = 5, UPDATE = 6, DISPLAY = 7, QUIT = 8;
    //Options for the two lists the user can choose from
    private static final int GROCERY = 1, PRICE = 2;

    private static final String welcomeMessage = """
            This program implements an interactive grocery list and price list builder.
            You can add new items or remove items from a grocery list or price list.
            You can also load a list from a file or save a current
            list to a file.
            """;
    //Prompts the user to make their selection for which list they are working with
    private static final String listPrompt = """
            Which list would you like to work with?
            %d: Grocery List
            %d: Price List
            """.formatted(GROCERY, PRICE);

    private static final String promptMessage = """
            What would you like to do?
            Please enter the number corresponding to the action you would like:
               %d: Load a list from a file
               %d: Save current list to a file
               %d: Add an item to the current list
               %d: Remove an item from the current list
               %d: Find an item by ID
               %d: Update an item within the list
               %d: Display the current list
               %d: Quit
            """.formatted(LOAD, SAVE, ADD, REMOVE, FIND, UPDATE, DISPLAY, QUIT);

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, welcomeMessage);
        GroceryList myGroceryList = new GroceryList();
        //Creates an empty price list
        PriceList myPriceList = new PriceList();

        int listChoice;
        int userSelection = 0;
        while (userSelection != QUIT) {
            //added for the user selction of which list
            try {
                listChoice = Integer.parseInt(
                        JOptionPane.showInputDialog(listPrompt));
                userSelection = Integer.parseInt(
                        JOptionPane.showInputDialog(promptMessage));
                //choses the correct process selection
                if (listChoice == GROCERY) {
                    //sends the user to grocerylist processSelection
                    processSelection(myGroceryList, userSelection);
                } else if (listChoice == PRICE) {
                    //sends the user to pricelist processSelection
                    processSelection(myPriceList, userSelection);
                } else {
                    //if the user enters a invalid input the error message will show
                    JOptionPane.showMessageDialog(null, "Invalid input",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException e) {
                //displays the error and why it occurred
                JOptionPane.showMessageDialog(null,
                        "A whole number must be entered for your selection!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                //catches any other error that may occur
                JOptionPane.showMessageDialog(null, "Error has occurred!",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void processSelection(GroceryList myGroceryList,
                                         int userSelection) {
        /* Remember that you can have text files in your project.
         * The following line will print the current working directory.
         * This is the directory where the program is running.
         * You can place your text files in this directory, and your program
         * will be able to find them using only the file name.
         */
        System.out.println("Your current working directory is: " +
                System.getProperty("user.dir"));
        // Declare variables to hold user input
        String fileName, category, name;
        int id, quantity;

        switch (userSelection) {
            case LOAD:
                try {
                    fileName = JOptionPane.showInputDialog(
                            "Please enter the name of the CSV file to load");
                    System.out.println("Opening the file '" + fileName + "'.");
                    //calls loadlistFromFile
                    myGroceryList.loadListFromFile(fileName);
                    //shows that the file has been loaded
                    JOptionPane.showMessageDialog(null, "File loaded!");
                } catch (FileNotFoundException e) {
                    //if file is not found error will display
                    JOptionPane.showMessageDialog(null, "File not found!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (InvalidFileFormatException e) {
                    //if the file is formated incorrectly the erro will display
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (ListFullException e) {
                    //if the list is full the error will display
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (DuplicateException e) {
                    //if there is a duplicate the error will display
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //if there is a bad number the error will display
                    JOptionPane.showMessageDialog(null,
                            "A row within has a bad number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catchs any other errors that may throw
                    JOptionPane.showMessageDialog(null,
                            "Error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case SAVE:
                try {
                    fileName = JOptionPane.showInputDialog(
                            "Enter the name of the CSV file to which to save");
                    myGroceryList.saveListToFile(fileName);
                    //show message that the file was saved
                    JOptionPane.showMessageDialog(null,
                            "File has been saved");
                } catch (IOException e) {
                    //if the file was not saved the error will display
                    JOptionPane.showMessageDialog(null,
                            "File not saved!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catchs any other errors that may throw
                    JOptionPane.showMessageDialog(null,
                            "Error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case ADD:
                try {
                    //checks the list to see if it is full if full itll throw
                    myGroceryList.totalCheck();
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Please enter an ID for the grocery item"));
                    category = JOptionPane.showInputDialog(
                            "Please enter the category for the grocery item");
                    name = JOptionPane.showInputDialog(
                            "Please enter a name for the grocery item");
                    quantity = Integer.parseInt(JOptionPane.showInputDialog(
                            "Please enter a quantity for the grocery item"));
                    //calls add item
                    myGroceryList.addItem(id, category, name, quantity);
                    //displays message that the item has been added
                    JOptionPane.showMessageDialog(null,
                            "Item ID: " + id + " has been added!");
                } catch (ListFullException e) {
                    //if the list is full the error will display
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (DuplicateException e) {
                    //if its a duplication issue the error will display
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //if the number isnt a whole number the error will display
                    JOptionPane.showMessageDialog(null,
                            "Enter a whole number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catches any other errors that may occur
                    JOptionPane.showMessageDialog(
                            null, "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case UPDATE:
                try {
                    //Asks user to enter the ID of the item that needs to be updated
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Enter the ID that requires updating: "));
                    myGroceryList.idCheck(id);
                    //Asks the user to enter the new category for the food
                    category = JOptionPane.showInputDialog(
                            "Enter the new category for this item: ");
                    //Asks the user to enter the new name of the item
                    name = JOptionPane.showInputDialog(
                            "Enter the name of the item: ");
                    //Asks the user for the quantity
                    quantity = Integer.parseInt(JOptionPane.showInputDialog(
                            "Enter the new quantity for the item: "));
                    myGroceryList.updateItem(id, category, name, quantity);
                    JOptionPane.showMessageDialog(
                            null, "ID: " + id + " has been updated");
                } catch (ItemNotFoundException e) {
                    //if the item cant be found the error will be displayed
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //if the number isnt a whole number the error will display
                    JOptionPane.showMessageDialog(null,
                            "Enter a whole number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catches any other errors that may occurr
                    JOptionPane.showMessageDialog(null,
                            "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case REMOVE:
                try {
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Please enter the ID of the item" +
                                    " you want to remove from the table"));
                    //calls idCheck method in AbstractList
                    myGroceryList.idCheck(id);
                    //calls removeItem in AbstractList
                    myGroceryList.removeItem(id);
                    //displays to the use that the item has been removed
                    JOptionPane.showMessageDialog(null,
                            "Item with ID " + id + " has been removed.");
                } catch (ItemNotFoundException e) {
                    //displays if the item is not found
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //displays if the user does not enter a number
                    JOptionPane.showMessageDialog(null,
                            "Enter a number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //displays if there are any other errors
                    JOptionPane.showMessageDialog(null,
                            "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case FIND:
                try {
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Enter the ID of the item you want to find."));
                    //checks to see if the item id can be found
                    //if it cant it will throw
                    myGroceryList.idCheck(id);
                    GroceryItem item = myGroceryList.findItem(id);
                    JOptionPane.showMessageDialog(null, item);
                } catch (ItemNotFoundException e) {
                    //displays if the item cant be found
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //displays if the user doesnt enter a whole number
                    JOptionPane.showMessageDialog(null,
                            "Enter a whole number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //displays if any other error throws
                    JOptionPane.showMessageDialog(null,
                            "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case DISPLAY:
                System.out.println(myGroceryList);
                Object[] cols = myGroceryList.getHeader();
                Object[][] rows = myGroceryList.getAllItems();
                JTable table = new JTable(rows,
                        cols); // Create a JTable to display the grocery list
                table.setEnabled(false); // Make the table read-only
                JScrollPane scrollPane = new JScrollPane(
                        table); // Add the table to a scroll pane. This adds a scroll bar to the table when there are many rows.
                JOptionPane.showMessageDialog(
                        null, scrollPane, "Current Grocery List",
                        JOptionPane.INFORMATION_MESSAGE);
                break;
            case QUIT:
                JOptionPane.showMessageDialog(null, "Have a nice day");
                break;
            default:
                JOptionPane.showMessageDialog(
                        null, "Invalid input", "Error",
                        JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void processSelection(PriceList myPriceList,
                                         int userSelection) {
        System.out.println("Your current working directory is: " +
                System.getProperty("user.dir"));
        // Declare variables to hold user input
        String fileName, name;
        int id;
        double price;
        switch (userSelection) {
            case LOAD:
                try {
                    fileName = JOptionPane.showInputDialog(
                            "Please enter the name of the CSV file to load");
                    System.out.println("Opening the file '" + fileName + "'.");
                    //calls loadListFromFile
                    myPriceList.loadListFromFile(fileName);
                    //shows that the file has been loaded
                    JOptionPane.showMessageDialog(null, "File loaded!");
                } catch (FileNotFoundException e) {
                    //displays error if file isnt found
                    JOptionPane.showMessageDialog(null, "File not found!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (InvalidFileFormatException e) {
                    //displays error if file isnt formated correctly
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (ListFullException e) {
                    //displays error if the list is full
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (DuplicateException e) {
                    //displays error if there is duplication
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //displays error if there is an improper number within
                    JOptionPane.showMessageDialog(null,
                            "A row within has a bad number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catches any other errors
                    JOptionPane.showMessageDialog(null,
                            "Error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case SAVE:
                try {
                    fileName = JOptionPane.showInputDialog(
                            "Please enter the name of the CSV file to which to save");
                    myPriceList.saveListToFile(fileName);
                    //show message that the file was saved
                    JOptionPane.showMessageDialog(null,
                            "File has been saved");
                } catch (IOException e) {
                    //displays if there is an error saving the file
                    JOptionPane.showMessageDialog(null,
                            "File not saved!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catches any other errors
                    JOptionPane.showMessageDialog(null,
                            "Error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case ADD:
                try {
                    //calls totalCheck from abstract list to see if the list is
                    //full. If full it will throw
                    myPriceList.totalCheck();
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Please enter an ID for the price item"));
                    name = JOptionPane.showInputDialog(
                            "Please enter a name for the price item");
                    price = Double.parseDouble(JOptionPane.showInputDialog(
                            "Please enter a price for the price item"));
                    //call to addItem
                    myPriceList.addItem(id, name, price);
                    //displays that item has been added
                    JOptionPane.showMessageDialog(null,
                            "Item ID: " + id + " has been added!");
                } catch (ListFullException e) {
                    //displays if the list is full
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (DuplicateException e) {
                    //displays if there is a duplication error
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //error displays if the user doesnt enter a number
                    JOptionPane.showMessageDialog(null,
                            "Please enter a number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catches any other errors
                    JOptionPane.showMessageDialog(null,
                            "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case UPDATE:
                try {
                    //Asks user to enter the ID of the item that needs to be updated
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Enter the ID of the item that needs to be updated: "));
                    //calls idCheck
                    myPriceList.idCheck(id);
                    //Asks the user to enter the new name of the item
                    name = JOptionPane.showInputDialog(
                            "Enter the name of the item: ");
                    //Asks the user for the price
                    price = Double.parseDouble(JOptionPane.showInputDialog(
                            "Enter the new price for the item: "));
                    //calls updateItem with inputed information
                    myPriceList.updateItem(id, name, price);
                    //displays that the item has been updated
                    JOptionPane.showMessageDialog(null,
                            "ID: " + id + " has been updated");
                } catch (ItemNotFoundException e) {
                    //displays if the item is not found
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //displays if the user does not enter a number
                    JOptionPane.showMessageDialog(null,
                            "Enter a number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //displays if there are any other errors
                    JOptionPane.showMessageDialog(null,
                            "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case REMOVE:
                try {
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Please enter the ID of the item you want to remove from the table"));
                    //call idCheck method in AbstractList
                    myPriceList.idCheck(id);
                    //calls removeItem method in AbstractList
                    myPriceList.removeItem(id);
                    //displays that the item has been removed
                    JOptionPane.showMessageDialog(null,
                            "Item with ID " + id + " has been removed.");
                } catch (ItemNotFoundException e) {
                    //displays if the item is not found
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //displays if the user does not enter a number
                    JOptionPane.showMessageDialog(null,
                            "Enter a number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //displays if there are any other errors
                    JOptionPane.showMessageDialog(null, "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case FIND:
                try {
                    id = Integer.parseInt(JOptionPane.showInputDialog(
                            "Please enter the ID of the item you want to find."));
                    //checks to see if the item id can be found
                    //if it cant it will throw
                    myPriceList.idCheck(id);
                    PriceItem item = myPriceList.findItem(id);
                    JOptionPane.showMessageDialog(null, item);
                } catch (ItemNotFoundException e) {
                    //displays error if the item isnt found
                    JOptionPane.showMessageDialog(null, e.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (NumberFormatException e) {
                    //displays error if a whole number wasnt entered
                    JOptionPane.showMessageDialog(null,
                            "Enter a whole number!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    //catches any other errors
                    JOptionPane.showMessageDialog(null, "An error has occurred!",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
                break;
            case DISPLAY:
                System.out.println(myPriceList);
                Object[] cols = myPriceList.getHeader();
                Object[][] rows = myPriceList.getAllItems();
                JTable table = new JTable(rows,
                        cols); // Create a JTable to display the price list
                table.setEnabled(false); // Make the table read-only
                JScrollPane scrollPane = new JScrollPane(
                        table); // Add the table to a scroll pane. This adds a scroll bar to the table when there are many rows.
                JOptionPane.showMessageDialog(null, scrollPane,
                        "Current Price List", JOptionPane.INFORMATION_MESSAGE);
                break;
            case QUIT:
                JOptionPane.showMessageDialog(null, "Have a nice day");
                break;
            default:
                JOptionPane.showMessageDialog(null,
                        "Invalid input", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

