package com.org.entity;

public class RequiredWeatherResponse {
    private String name;
    private String region;
    private String country;
    private double temp_c;
    private double temp_f;
    private String text;
    private String icon;

    public RequiredWeatherResponse() {
    }

    public RequiredWeatherResponse(String name, String region, String country,
                                   double temp_c, double temp_f, String text, String icon) {
        this.name = name;
        this.region = region;
        this.country = country;
        this.temp_c = temp_c;
        this.temp_f = temp_f;
        this.text = text;
        this.icon = icon;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getCountry() {
        return country;
    }

    public double getTemp_c() {
        return temp_c;
    }

    public double getTemp_f() {
        return temp_f;
    }

    public String getText() {
        return text;
    }

    public String getIcon() {
        return icon;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setTemp_c(double temp_c) {
        this.temp_c = temp_c;
    }

    public void setTemp_f(double temp_f) {
        this.temp_f = temp_f;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }
}
