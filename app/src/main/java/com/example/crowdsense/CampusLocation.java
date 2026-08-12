package com.example.crowdsense;

public class CampusLocation {

    private String name;
    private String location;
    private int peopleCount;
    private String crowdStatus;
    private int image;

    public CampusLocation(
            String name,
            String location,
            int peopleCount,
            String crowdStatus,
            int image) {

        this.name = name;
        this.location = location;
        this.peopleCount = peopleCount;
        this.crowdStatus = crowdStatus;
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public int getPeopleCount() {
        return peopleCount;
    }

    public String getCrowdStatus() {
        return crowdStatus;
    }

    public int getImage() {
        return image;
    }

    public void setPeopleCount(int peopleCount) {
        this.peopleCount = peopleCount;
    }

    public void setCrowdStatus(String crowdStatus) {
        this.crowdStatus = crowdStatus;
    }
}