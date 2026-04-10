public class Usage {

    // Fields — changed to private
    private Integer usageId;
    private Integer timesWorn;
    private String lastWornDate;
    private String season;
    private String itemName;

    // Parameterized constructor
    public Usage(Integer usageId, Integer timesWorn, String lastWornDate, String season, String itemName) {
        this.usageId = usageId;
        this.timesWorn = timesWorn;
        this.lastWornDate = lastWornDate;
        this.season = season;
        this.itemName = itemName;
    }

    // Accessors and mutators (getters and setters)
    public Integer getUsageId() {
        return usageId;
    }

    public void setUsageId(Integer usageId) {
        this.usageId = usageId;
    }

    public Integer getTimesWorn() {
        return timesWorn;
    }

    public void setTimesWorn(Integer timesWorn) {
        this.timesWorn = timesWorn;
    }

    public String getLastWornDate() {
        return lastWornDate;
    }

    public void setLastWornDate(String lastWornDate) {
        this.lastWornDate = lastWornDate;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    // toString() override
    @Override
    public String toString() {
        return "Usage{" +
                "usageId=" + usageId +
                ", timesWorn=" + timesWorn +
                ", lastWornDate='" + lastWornDate + '\'' +
                ", season='" + season + '\'' +
                ", itemName='" + itemName + '\'' +
                '}';
    }
}
