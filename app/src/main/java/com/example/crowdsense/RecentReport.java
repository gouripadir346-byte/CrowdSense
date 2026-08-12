package com.example.crowdsense;

public class RecentReport {

    private String placeName;
    private String location;
    private String crowd;
    private int image;

    public RecentReport(String placeName,
                        String location,
                        String crowd,
                        int image) {

        this.placeName = placeName;
        this.location = location;
        this.crowd = crowd;
        this.image = image;
    }

    public String getPlaceName() {
        return placeName;
    }

    public String getLocation() {
        return location;
    }

    public String getCrowd() {
        return crowd;
    }

    public int getImage() {
        return image;
    }
}