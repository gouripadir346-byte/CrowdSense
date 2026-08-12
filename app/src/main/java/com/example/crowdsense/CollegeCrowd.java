package com.example.crowdsense;

public class CollegeCrowd {

    private String locationName;
    private String description;
    private int peopleCount;
    private String crowdStatus;
    private int imageResource;

    public CollegeCrowd(
            String locationName,
            String description,
            int peopleCount,
            String crowdStatus,
            int imageResource) {

        this.locationName = locationName;
        this.description = description;
        this.peopleCount = peopleCount;
        this.crowdStatus = crowdStatus;
        this.imageResource = imageResource;
    }

    // =====================================================
    // LOCATION NAME
    // =====================================================

    public String getLocationName() {
        return locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    // =====================================================
    // DESCRIPTION
    // =====================================================

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // =====================================================
    // PEOPLE COUNT
    // =====================================================

    public int getPeopleCount() {
        return peopleCount;
    }

    public void setPeopleCount(int peopleCount) {
        this.peopleCount = peopleCount;
    }

    // =====================================================
    // CROWD STATUS
    // =====================================================

    public String getCrowdStatus() {
        return crowdStatus;
    }

    public void setCrowdStatus(String crowdStatus) {
        this.crowdStatus = crowdStatus;
    }

    // =====================================================
    // IMAGE
    // =====================================================

    public int getImageResource() {
        return imageResource;
    }

    public void setImageResource(int imageResource) {
        this.imageResource = imageResource;
    }
}