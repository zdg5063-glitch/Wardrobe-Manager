public class Wardrobe {

    private Integer wardrobeId;
    private Integer totalItems;
    private String ownerName;
    private String seasonFocus;
    private Double totalValue;

    public Wardrobe(Integer wardrobeId, Integer totalItems, String ownerName, String seasonFocus, Double totalValue) {
        this.wardrobeId = wardrobeId;
        this.totalItems = totalItems;
        this.ownerName = ownerName;
        this.seasonFocus = seasonFocus;
        this.totalValue = totalValue;
    }

    public Wardrobe() {

    }

    public Integer getWardrobeId() {
        return wardrobeId;
    }

    public void setWardrobeId(Integer wardrobeId) {
        this.wardrobeId = wardrobeId;
    }

    public Integer getTotalItems() {
        return totalItems;
    }

    public void setTotalItems(Integer totalItems) {
        this.totalItems = totalItems;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getSeasonFocus() {
        return seasonFocus;
    }

    public void setSeasonFocus(String seasonFocus) {
        this.seasonFocus = seasonFocus;
    }

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }

    @Override
    public String toString() {
        return "Wardrobe{" +
                "wardrobeId=" + wardrobeId +
                ", totalItems=" + totalItems +
                ", ownerName='" + ownerName + '\'' +
                ", seasonFocus='" + seasonFocus + '\'' +
                ", totalValue=" + totalValue +
                '}';
    }
}
