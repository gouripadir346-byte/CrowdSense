package com.example.crowdsense;

public class TrendingPlace {

    private String name;
    private String location;
    private String rating;
    private String crowd;
    private int image;
    private double latitude;
    private double longitude;

    public TrendingPlace(String name,
                         String location,
                         String rating,
                         String crowd,
                         int image,
                         double latitude,
                         double longitude) {

        this.name = name;
        this.location = location;
        this.rating = rating;
        this.crowd = crowd;
        this.image = image;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getRating() {
        return rating;
    }

    public String getCrowd() {
        return crowd;
    }

    public int getImage() {
        return image;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}