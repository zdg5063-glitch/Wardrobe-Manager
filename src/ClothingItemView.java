import javax.swing.*;
import java.awt.*;

public class ClothingItemView extends JFrame {

    private JTextField nameField = new JTextField(15);

    private JComboBox<String> typeComboBox = new JComboBox<>(new String[]{"Top", "Bottom", "Footwear", "Outerwear"});
    private JComboBox<String> sizeComboBox = new JComboBox<>(new String[]{"XS", "S", "M", "L", "XL", "XXL"});
    private JComboBox<String> seasonComboBox = new JComboBox<>(new String[]{"Spring", "Summer", "Fall", "Winter"});

    private JTextField colorField = new JTextField(15);
    private JTextField brandField = new JTextField(15);
    private JTextField priceField = new JTextField(15);
    private JTextField itemIdField = new JTextField(15);
    private JTextField fitField = new JTextField(15);
    private JTextField materialField = new JTextField(15);
    private JTextField timesWornField = new JTextField(15);

//    private JButton prevButton = new JButton("<--");
//    private JButton nextButton = new JButton("-->");
//    private JButton newButton = new JButton("New Item");
    private JButton addButton = new JButton("Save Item");
//    private JButton updateButton = new JButton("Edit Item");
    private JButton deleteButton = new JButton("Delete Item");
    private JButton clearButton = new JButton("Clear Item Fields");
    private JButton exitButton = new JButton("Exit");

    public ClothingItemView() {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception e) { e.printStackTrace(); }

        setTitle("Clothing Item Manager");
        setSize(700, 900);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // only closes this window
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(12, 24));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(36, 24, 24, 24));

        JLabel titleLabel = new JLabel("Clothing Item Manager", JLabel.CENTER);
        titleLabel.setFont(new Font("Helvetica", Font.BOLD, 32));
        mainPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Wardrobe Item Details"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 36, 8, 36);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        int y = 0;

        addFormRow(formPanel, gbc, y++, "Name:", nameField);
        addFormRow(formPanel, gbc, y++, "Item Type:", typeComboBox);
        addFormRow(formPanel, gbc, y++, "Color:", colorField);
        addFormRow(formPanel, gbc, y++, "Brand:", brandField);
        addFormRow(formPanel, gbc, y++, "Price:", priceField);
        addFormRow(formPanel, gbc, y++, "Size:", sizeComboBox);
        addFormRow(formPanel, gbc, y++, "Fit:", fitField);
        addFormRow(formPanel, gbc, y++, "Material:", materialField);
        addFormRow(formPanel, gbc, y++, "Times Worn:", timesWornField);
        addFormRow(formPanel, gbc, y++, "Season:", seasonComboBox);

        mainPanel.add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 12, 24));
        JPanel navPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 4));
//        navPanel.add(prevButton);
//        navPanel.add(nextButton);

        JPanel crudPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
//        crudPanel.add(newButton);
        crudPanel.add(addButton);
//        crudPanel.add(updateButton);
        crudPanel.add(deleteButton);
        crudPanel.add(clearButton);
        crudPanel.add(exitButton);

        buttonPanel.add(navPanel);
        buttonPanel.add(crudPanel);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int y,
                            String labelText, JComponent component) {
        gbc.gridx = 0; gbc.gridy = y; gbc.weightx = 0;
        panel.add(new JLabel(labelText), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(component, gbc);
    }

    public JTextField getNameField() { return nameField; }
    public JTextField getColorField() { return colorField; }
    public JTextField getBrandField() { return brandField; }
    public JTextField getPriceField() { return priceField; }
    public JTextField getItemIdField() { return itemIdField; }
    public JTextField getFitField() { return fitField; }
    public JTextField getMaterialField() { return materialField; }
    public JTextField getTimesWornField() { return timesWornField; }

//    public JButton getPrevButton() { return prevButton; }
//    public JButton getNextButton() { return nextButton; }
//    public JButton getNewButton() { return newButton; }
    public JButton getAddButton() { return addButton; }
//    public JButton getUpdateButton() { return updateButton; }
    public JButton getDeleteButton() { return deleteButton; }
    public JButton getClearButton() { return clearButton; }
    public JButton getExitButton() { return exitButton; }

    public String getSelectedType() { return (String) typeComboBox.getSelectedItem(); }
    public void setSelectedType(String category) { typeComboBox.setSelectedItem(category); }

    public String getSelectedSize() { return (String) sizeComboBox.getSelectedItem(); }
    public void setSelectedSize(String size) { sizeComboBox.setSelectedItem(size); }

    public String getSelectedSeason() { return (String) seasonComboBox.getSelectedItem(); }
    public void setSelectedSeason(String season) { seasonComboBox.setSelectedItem(season); }
}

