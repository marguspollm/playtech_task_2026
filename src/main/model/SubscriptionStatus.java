package model;

public enum SubscriptionStatus {
    Y("Y"), N("N");

    private final String label;

    SubscriptionStatus(String label) {
        this.label = label;
    }

}
