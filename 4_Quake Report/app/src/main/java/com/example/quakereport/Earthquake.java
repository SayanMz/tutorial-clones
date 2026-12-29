package com.example.quakereport;

public class Earthquake {

//    local variables to store the data.
    private double mMagnitude;  private long mTimeInMilliseconds;    private String mLocation, mUrl;

//    value setters.
    public Earthquake(double magnitude, String location, long timeInMilliseconds, String url) {
    mMagnitude = magnitude; mLocation = location; mTimeInMilliseconds = timeInMilliseconds; mUrl = url; }

//    value getters.
    public double getMagnitude() {
        return mMagnitude;
    }
    public String getLocation() {
        return mLocation;
    }
    public long getTimeInMilliseconds() {
        return mTimeInMilliseconds;
    }
    public String getUrl() {
        return mUrl;
    }
}
