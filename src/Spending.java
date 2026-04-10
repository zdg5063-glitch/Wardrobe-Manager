public class Spending {

    // Fields — changed to private
    private Integer spendingId;
    private Double totalSpent;
    private Double averageItemCost;
    private String highestSpendingCategory;
    private String trackingPeriod;

    // Parameterized constructor
    public Spending(Integer spendingId, Double totalSpent, Double averageItemCost, String highestSpendingCategory, String trackingPeriod) {
        this.spendingId = spendingId;
        this.totalSpent = totalSpent;
        this.averageItemCost = averageItemCost;
        this.highestSpendingCategory = highestSpendingCategory;
        this.trackingPeriod = trackingPeriod;
    }

    // Accessors and mutators (getters and setters)
    public Integer getSpendingId() {
        return spendingId;
    }

    public void setSpendingId(Integer spendingId) {
        this.spendingId = spendingId;
    }

    public Double getTotalSpent() {
        return totalSpent;
    }

    public void setTotalSpent(Double totalSpent) {
        this.totalSpent = totalSpent;
    }

    public Double getAverageItemCost() {
        return averageItemCost;
    }

    public void setAverageItemCost(Double averageItemCost) {
        this.averageItemCost = averageItemCost;
    }

    public String getHighestCategory() {
        return highestSpendingCategory;
    }

    public void setHighestCategory(String highestCategory) {
        this.highestSpendingCategory = highestCategory;
    }

    public String getTrackingPeriod() {
        return trackingPeriod;
    }

    public void setTrackingPeriod(String trackingPeriod) {
        this.trackingPeriod = trackingPeriod;
    }

    // toString() override
    @Override
    public String toString() {
        return "Spending{" +
                "spendingId=" + spendingId +
                ", totalSpent=" + totalSpent +
                ", averageItemCost=" + averageItemCost +
                ", highestSpendingCategory='" + highestSpendingCategory + '\'' +
                ", trackingPeriod='" + trackingPeriod + '\'' +
                '}';
    }
}
