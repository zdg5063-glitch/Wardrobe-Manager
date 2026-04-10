import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class ClothingItemTableModel extends AbstractTableModel {

    private final String[] columnNames = {
            "ID", "Name", "Category", "Brand", "Color", "Price"
    };

    private ArrayList<ClothingItem> items;

    public ClothingItemTableModel(ArrayList<ClothingItem> items) {
        this.items = items;
    }

    @Override
    public int getRowCount() {
        return items.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int col) {
        return columnNames[col];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ClothingItem item = items.get(rowIndex);
        switch (columnIndex) {
            case 0: return item.getItemId();
            case 1: return item.getName();
            case 2: return item.getCategory();
            case 3: return item.getBrand();
            case 4: return item.getColor();
            case 5: return item.getPrice();
            default: return null;
        }
    }

    // table refreshes when items are changed
    public void refresh() {
        fireTableDataChanged();
    }

    // Accessor for items
    public ArrayList<ClothingItem> getItems() {
        return items;
    }
}