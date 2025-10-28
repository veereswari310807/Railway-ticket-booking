package com.railway.app;

public class Train {
    private String trainId;
    private String trainName;
    private int capacity;

    public Train(String trainId, String trainName, int capacity) {
        this.trainId = trainId;
        this.trainName = trainName;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return "Train{" +
                "trainId='" + trainId + '\'' +
                ", trainName='" + trainName + '\'' +
                ", capacity=" + capacity +
                '}';
    }
}