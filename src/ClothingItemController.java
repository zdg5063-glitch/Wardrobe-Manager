import javax.swing.*;

public class ClothingItemController {
    private ClothingItemList itemList;
    private ClothingItemView itemView;
    private ClothingItemTableModel tableModel;
    private ClothingItemListUI listUI;
    private PurchaseList purchaseList; //new 3/24/26
    private int currentIndex = 0;
    private boolean creatingNew = false;

    private int nextItemId = 1; // Auto-increment ID

    public ClothingItemController() {
        itemList = new ClothingItemList();
        purchaseList = new PurchaseList(); //new 3/24/26

        tableModel = new ClothingItemTableModel(itemList.getItems());
        listUI = new ClothingItemListUI(this);

        listUI.setVisible(true);
    }

    public ClothingItemTableModel getTableModel() {
        return tableModel;
    }

    // ===================== STEP 2 METHODS =====================
    // Open viewer for adding a new item
    public void openDetailViewForAdd() {
        itemView = new ClothingItemView();
        attachListeners();
        clearFields();       // empty fields for Add
        creatingNew = true;
        currentIndex = -1;
        itemView.setVisible(true);
    }


    // Open viewer for editing an existing item
    public void openDetailViewForEdit(int selectedRow) {
        if (selectedRow < 0 || selectedRow >= itemList.size()) return;
        itemView = new ClothingItemView();
        attachListeners();
        currentIndex = selectedRow;
        displayCurrentItem(); // pre-fill fields
        itemView.setVisible(true);
    }

    // Open viewer for deleting an item (for confirmation)
    public void openDetailViewForDelete(int selectedRow) {
        if (selectedRow < 0 || selectedRow >= itemList.size()) return;
        itemView = new ClothingItemView();
        attachListeners();
        currentIndex = selectedRow;
        displayCurrentItem();
        // optionally, disable editing if desired
        itemView.setVisible(true);
    }
    // ============================================================

    public void openDetailView(int selectedRow) {
        itemView = new ClothingItemView(); // create frame

        attachListeners(); // attach buttons before showing

        // setup fields
        if (selectedRow >= 0 && itemList.size() > 0) {
            currentIndex = selectedRow;
            displayCurrentItem();
            creatingNew = false;
        } else {
            clearFields();
            creatingNew = true;
            currentIndex = -1;
        }

        itemView.setVisible(true); // finally show the frame
    }

    private void displayCurrentItem() {
        if (itemList.size() == 0 || currentIndex < 0) {
            clearFields();
            return;
        }

        ClothingItem item = itemList.get(currentIndex);

        itemView.getNameField().setText(item.getName());
        itemView.setSelectedType(item.getCategory());
        itemView.getColorField().setText(item.getColor());
        itemView.getBrandField().setText(item.getBrand());
        itemView.getPriceField().setText(item.getPrice().toString());
        itemView.getItemIdField().setText(String.valueOf(item.getItemId()));
        itemView.setSelectedSize(item.getSize());
        itemView.getFitField().setText(item.getFit());
        itemView.getMaterialField().setText(item.getMaterial());
        itemView.getTimesWornField().setText(item.getTimesWorn().toString());
        itemView.setSelectedSeason(item.getSeason());

        creatingNew = false;
    }

    private void clearFields() {
        itemView.getNameField().setText("");
        itemView.setSelectedType("Top");
        itemView.getColorField().setText("");
        itemView.getBrandField().setText("");
        itemView.getPriceField().setText("");
        itemView.getItemIdField().setText("");
        itemView.setSelectedSize("M");
        itemView.getFitField().setText("");
        itemView.getMaterialField().setText("");
        itemView.getTimesWornField().setText("");
        itemView.setSelectedSeason("Spring");
    }

    private void attachListeners() {
//        itemView.getNextButton().addActionListener(e -> nextItem());
//        itemView.getPrevButton().addActionListener(e -> prevItem());

//        itemView.getNewButton().addActionListener(e -> prepareNewItem());

        itemView.getAddButton().addActionListener(e -> addItem());
//        itemView.getUpdateButton().addActionListener(e -> updateItem());
        itemView.getDeleteButton().addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    itemView,                                // parent component
                    "Are you sure you want to delete this item?", // message
                    "Confirm Delete",                        // title
                    JOptionPane.YES_NO_OPTION                // options
            );

            if (choice == JOptionPane.YES_OPTION) {
                deleteItem(); // call the existing delete method
            }
        });
        itemView.getClearButton().addActionListener(e -> clearFields());

// Replace with:
        itemView.getClearButton().addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    itemView,                                // parent component
                    "Are you sure you want to clear all fields?", // message
                    "Confirm Clear",                          // title
                    JOptionPane.YES_NO_OPTION                 // options
            );

            if (choice == JOptionPane.YES_OPTION) {
                clearFields();
            }
        });

        //displays an exit message for user UI/UX fix
        itemView.getExitButton().addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                    itemView,
                    "Are you sure you want to close this window?",
                    "Confirm Close",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                itemView.dispose();  // closes ONLY this detail view window
            }
        });
    }

    private void prepareNewItem() {
        clearFields();
        creatingNew = true;
        currentIndex = -1;
    }

    private void nextItem() {
        if (creatingNew) {
            JOptionPane.showMessageDialog(itemView, "Finish adding the new item first.");
            return;
        }

        if (currentIndex < itemList.size() - 1) {
            currentIndex++;
            displayCurrentItem();
        } else {
            JOptionPane.showMessageDialog(itemView, "You're at the last item!");
        }
    }

    private void prevItem() {
        if (creatingNew) {
            JOptionPane.showMessageDialog(itemView, "Finish adding the new item first.");
            return;
        }

        if (currentIndex > 0) {
            currentIndex--;
            displayCurrentItem();
        } else {
            JOptionPane.showMessageDialog(itemView, "You're at the first item!");
        }
    }

    private void addItem() {
        if (!creatingNew) {
            JOptionPane.showMessageDialog(itemView, "Click 'New' before adding a new item.");
            return;
        }

        if (itemView.getNameField().getText().isEmpty() ||
                itemView.getPriceField().getText().isEmpty()) {
            JOptionPane.showMessageDialog(itemView, "Name and Price cannot be empty.");
            return;
        }

        try {
            prepareNextItemId();
            int autoId = nextItemId++;
            itemView.getItemIdField().setText(String.valueOf(autoId));

            ClothingItem newItem = buildItemFromFields();
            itemList.add(newItem);

            // CREATE PURCHASE
            Purchase purchase = new Purchase(
                    purchaseList.getPurchases().size() + 1,
                    newItem.getItemId(),
                    "Default Store",
                    "2026-03-24",
                    newItem.getPrice()
            );
            purchaseList.add(purchase);

            tableModel.refresh();
            creatingNew = false;
            currentIndex = itemList.size() - 1;
            displayCurrentItem();
            JOptionPane.showMessageDialog(itemView, newItem.getCategory() + " added successfully!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(itemView, "Invalid number input.");
        }
    }

    private void updateItem() {
        if (creatingNew) {
            JOptionPane.showMessageDialog(itemView, "You are creating a new item. Click Add instead.");
            return;
        }

        if (itemList.size() == 0) {
            JOptionPane.showMessageDialog(itemView, "No items to update!");
            return;
        }

        try {
            ClothingItem updatedItem = buildItemFromFields();
            itemList.update(currentIndex, updatedItem);
            tableModel.refresh();
            displayCurrentItem();
            JOptionPane.showMessageDialog(itemView, updatedItem.getCategory() + " updated successfully!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(itemView, "Invalid number input.");
        }
    }

    private void deleteItem() {
        if (creatingNew) {
            JOptionPane.showMessageDialog(itemView, "Cannot delete while creating a new item.");
            return;
        }


        if (itemList.size() == 0) {
            JOptionPane.showMessageDialog(itemView, "No items to delete.");
            return;
        }

        itemList.remove(currentIndex);
        tableModel.refresh();

        if (currentIndex >= itemList.size()) {
            currentIndex = itemList.size() - 1;
        }

        displayCurrentItem();
        JOptionPane.showMessageDialog(itemView, "Item deleted successfully.");
    }

    private void prepareNextItemId() {
        nextItemId = 1; // default
        for (ClothingItem item : itemList.getItems()) {
            if (item.getItemId() >= nextItemId) {
                nextItemId = item.getItemId() + 1;
            }
        }
    }



    private ClothingItem buildItemFromFields() {
        String type = itemView.getSelectedType();
        String name = itemView.getNameField().getText();
        String color = itemView.getColorField().getText();
        String brand = itemView.getBrandField().getText();
        double price = Double.parseDouble(itemView.getPriceField().getText());
        int id = Integer.parseInt(itemView.getItemIdField().getText());
        String size = itemView.getSelectedSize();
        String fit = itemView.getFitField().getText();
        String material = itemView.getMaterialField().getText();
        int timesWorn = Integer.parseInt(itemView.getTimesWornField().getText());
        String season = itemView.getSelectedSeason();

        switch (type) {
            case "Top": return new Top(name, type, color, brand, price, id, size, fit, material, timesWorn, season, "Short");
            case "Bottom": return new Bottom(name, type, color, brand, price, id, size, fit, material, timesWorn, season, 32, 32, "Straight");
            case "Footwear": return new Footwear(name, type, color, brand, price, id, size, fit, material, timesWorn, season, 10.0, "Sneakers");
            case "Outerwear": return new Outerwear(name, type, color, brand, price, id, size, fit, material, timesWorn, season, true, "Jacket");
            default: return null;
        }
    }

    public void deleteItemFromList(int modelRow) {
        if (modelRow < 0 || modelRow >= itemList.size()) return;

        itemList.remove(modelRow);      // remove from the data
        tableModel.refresh();            // refresh table
    }
}

