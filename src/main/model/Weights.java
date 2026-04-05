package model;

public class Weights {
    private final double categoryWeight = 0.20;
    private final double engagementWeight = 0.30;
    private final double viewWeight = 0.35; 
    private final double subscriberWeight = 0.05;
    private final double genderWeight = 0.05;
    private final double ageWeight = 0.05;

    public Weights() {
    }

    public double getCategoryWeight() {
        return categoryWeight;
    }

    public double getEngagementWeight() {
        return engagementWeight;
    }

    public double getViewWeight() {
        return viewWeight;
    }

    public double getSubscriberWeight() {
        return subscriberWeight;
    }

    public double getGenderWeight() {
        return genderWeight;
    }

    public double getAgeWeight() {
        return ageWeight;
    }
}
