package com.surfmind.model;

public class SurfData {

    private double waveHeight;
    private String wind;
    private int temperature;

    public SurfData() {
    }

    public SurfData(double waveHeight, String wind, int temperature) {
        this.waveHeight = waveHeight;
        this.wind = wind;
        this.temperature = temperature;
    }

    public double getWaveHeight() {
        return waveHeight;
    }

    public void setWaveHeight(double waveHeight) {
        this.waveHeight = waveHeight;
    }

    public String getWind() {
        return wind;
    }

    public void setWind(String wind) {
        this.wind = wind;
    }

    public int getTemperature() {
        return temperature;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }
}