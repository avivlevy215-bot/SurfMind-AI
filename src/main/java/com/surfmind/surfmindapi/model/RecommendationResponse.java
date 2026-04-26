package com.surfmind.model;

public class RecommendationResponse {

    private String spot;
    private SurfData surfData;
    private String recommendation;

    public RecommendationResponse() {
    }

    public RecommendationResponse(String spot,
                                  SurfData surfData,
                                  String recommendation) {

        this.spot = spot;
        this.surfData = surfData;
        this.recommendation = recommendation;
    }

    public String getSpot() {
        return spot;
    }

    public void setSpot(String spot) {
        this.spot = spot;
    }

    public SurfData getSurfData() {
        return surfData;
    }

    public void setSurfData(SurfData surfData) {
        this.surfData = surfData;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public void setRecommendation(String recommendation) {
        this.recommendation = recommendation;
    }
}