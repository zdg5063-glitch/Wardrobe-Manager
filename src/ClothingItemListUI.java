import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ClothingItemListUI extends JFrame {

    private ClothingItemController controller;
    private JTable itemTable;
    private JButton openButton;
    private JButton newButton;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;

    public ClothingItemListUI(ClothingItemController controller) {
        this.controller = controller;

        setTitle("Wardrobe List View");
        setSize(800, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // table setup
        itemTable = new JTable(controller.getTableModel());
        itemTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(itemTable);
        add(scrollPane, BorderLayout.CENTER);

        // button panel
        JPanel buttonPanel = new JPanel();

        openButton = new JButton("Open Detail View");
        newButton = new JButton("New Item");
        addButton = new JButton("Add Item");
        editButton = new JButton("Edit Item");
        deleteButton = new JButton("Delete Item");

        buttonPanel.add(openButton);
        buttonPanel.add(newButton);
        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // ================== Button Listeners ==================
        // Open selected item
        openButton.addActionListener(e -> openSelectedItem());

        // New item
        newButton.addActionListener(e -> controller.openDetailViewForAdd());

        // Add item
        addButton.addActionListener(e -> controller.openDetailViewForAdd());

        // Edit selected item
        editButton.addActionListener(e -> {
            int selectedRow = itemTable.getSelectedRow();
            if (selectedRow >= 0) {
                int modelRow = itemTable.convertRowIndexToModel(selectedRow);
                controller.openDetailViewForEdit(modelRow);
            } else {
                JOptionPane.showMessageDialog(this, "Select an item to edit.");
            }
        });

        // Delete selected item
        deleteButton.addActionListener(e -> {
            int selectedRow = itemTable.getSelectedRow();
            if (selectedRow < 0) {
                JOptionPane.showMessageDialog(this, "Select an item to delete.");
                return;
            }

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to delete this item?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                int modelRow = itemTable.convertRowIndexToModel(selectedRow);
                controller.deleteItemFromList(modelRow); // call a new method in the controller

                // Show success message
                JOptionPane.showMessageDialog(this, "Item deleted successfully!");
            }
        });

        // Double-click row to open
        itemTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    openSelectedItem();
                }
            }
        });

        setVisible(true);
    }

    private void openSelectedItem() {
        int selectedRow = itemTable.getSelectedRow();

        if (selectedRow >= 0) {
            int modelRow = itemTable.convertRowIndexToModel(selectedRow);
            controller.openDetailViewForEdit(modelRow);
        } else {
            JOptionPane.showMessageDialog(this, "Select an item to view details.");
        }
    }
}