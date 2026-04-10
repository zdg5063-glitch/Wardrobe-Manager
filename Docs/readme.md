# Wardrobe Manager
* Zachary Gleiter
* Ken Smith
* IST 261
* Spring 2026

# Project Summary:
Create an application that helps users track their wardrobe.
# Most Current Assignment: M08-A01: Implementing a LinkedList
* Created two new classes: SortedWardrobeList.java (with 8 test items) and BasicClothingItem.java
* Added code to Main.java that outputs ordered results in terminal.
* I decided to sort items by price in a linked list.
* Read below for UX improvements that I made.
# UX Improvements:
* Added: dropdown menus for: Size(xs, s, m, l, xl, xxl) and Season (winter, spring, summer, fall)
* Removed: ID field from item interface and made ID automatically increase on the table upon creation of new item. 
* Fixed: the exit button error and added YES/NO options
* Added: "New Item", "Add Item", and "Edit Item" buttons to the list UI and removed those buttons from the item detail UI as well as the "<-- -->" buttons.
* Added: YES/NO options to "clear item fields" and "delete" buttons
* Removed: "edit item" button on the item view UI.
* Fixed: Delete button bug that didn't work in the list view.

# M07-A01: Persistent Data Strategy and Implementation
* Serialized ClothingItem.java, Item.java, and Purchase.java
* Created a data directory to write files.
* Created new class: PurchaseList.java
* Tested that items can be added through the interface and saved.
* MOVING FORWARD:
* I started to change the names of buttons.
* I need to do more UX work with these buttons. 





# M06-A01 Implementing the List-Detail Pattern
* Run from Main.java****
* Created 2 new classes: ClothingItemModel.java & ClothingItemListUI.java
* Modified ClothingItemController.java, ClothingItemList.java and ClothingItemView.java
* Scrollable JTable was implemented
* Detail view is present and can edit items in the JTable
* Added about a dozen more model objects to the JTable
* 6 attribute columns are displayed: ID, Name, Category, Brand, Color and Price.
* User can double click on items to drill into detail view.
* User can add items to the JTable through the detail view.
* JTable updates when items are modified.
* I tested everything to ensure compliance with requirements.
* MOVING FORWARD: I want to work on UX things like:
* When a user clicks delete, a frame should open so that users can confirm that action. Same with other actions.
* When clicking "previous" and "next", the item index displays.
* Design additions like color, I want it to look like a modern application. 

# M05-A01: Simple MVC Application
![My MVC diagram](Docs/Images/MVCdiagram.png)

* THIS APP IS RAN FROM THE Main.java FILE
* Chose ClothingItem as the model class, since it allows for more detail than the Item class.
* Created 3 new classes: ClothingItemView.java, ClothingItemController.java, and ClothingItemList.java. View the diagram above to see the functions added to each new class.
* Removed all test objects from the main file and replaced it with new controller class. Main class creates an instance of ClothingItemController class. The item in the first position of the array list is displayed.  
* Designed the View file so that it is easy to understand at this stage.
* Added a "new" button for better UX, it seemed like I was overriding an already existing item in the array when using the "add" button so I implemented the "new button".



# M04_A01: Implementing Inheritance and Interfaces
* Chose Item.java as the superclass.
* Subclasses created: ClothingItem.java, Top.java, Bottom.java, Footwear.java, Outerwear.java.
* Interface Trackable.java created. All subclasses implement Trackable.
* The UML diagram below better visualizes my project architecture:
# UML diagram for added classes:
  ![My UML diagram](Docs/Images/ItemUMLDiagram.png)
# Other Additions:
* Instantiated the new subclasses in the Main.java class
* Added getters and setters to ClothingItem.java and Item.java.
* Implemented override methods in each subclass: wearItem() and costPerWear().
* Added a TestInheritInterface.java class to the Test folder and created an ArrayList clothingItem
* Instantiated clothing items (top, bottom, footwear, outerwear). (This class compiles successfully.)








# Writing Model Unit Tests:
* Added a test directory to the root
* Placed the following files into it:
* Created a TestHarness class that tests ITEM and WARDROBE classes in the src directory.
* Created PURCHASEtest and SPENDINGtest classes in the test directory.
* The only class that does not have a test is USAGE.


# Main.java is the class that runs this program.

# M02_A01
# Identifying Model Classes:
* Item.java
* Wardrobe.java
* Purchase.java
* Usage.java
* Spending.java



