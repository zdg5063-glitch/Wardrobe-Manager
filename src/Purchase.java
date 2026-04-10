import java.io.Serializable;

public class Purchase implements Serializable {

    // Fields (attributes) — changed to private
    private Integer purchaseId;
    private Integer itemId;
    private String storeName;
    private String purchaseDate;
    private Double purchasePrice;

    // Parameterized constructor
    public Purchase(Integer purchaseId, Integer itemId, String storeName, String purchaseDate, Double purchasePrice) {
        this.purchaseId = purchaseId;
        this.itemId = itemId;
        this.storeName = storeName;
        this.purchaseDate = purchaseDate;
        this.purchasePrice = purchasePrice;
    }

    //FOR THE PURCHASETEST FILE
    public Purchase() {

    }

    // Accessors and mutators (getters and setters)
    public Integer getPurchaseId() {
        return purchaseId;
    }

    public void setPurchaseId(Integer purchaseId) {
        this.purchaseId = purchaseId;
    }

    public Integer getItemId() {
        return itemId;
    }

    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getPurchaseDate() {
        return purchaseDate;
    }

    public void setPurchaseDate(String purchaseDate) {
        this.purchaseDate = purchaseDate;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    // toString() override
    @Override
    public String toString() {
        return "Purchase{" +
                "purchaseId=" + purchaseId +
                ", itemId='" + itemId + '\'' +
                ", storeName='" + storeName + '\'' +
                ", purchaseDate='" + purchaseDate + '\'' +
                ", purchasePrice=" + purchasePrice +
                '}';
    }
}
