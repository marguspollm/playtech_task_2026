package model;

import java.util.List;
import java.util.Map;

public class ValuesConfig {
    private final int BASE_BID = 30;
    private double bidCorrection = 1;

    private static final Map<AgeBracket, Double> AGE_VALUES = Map.of(
            AgeBracket.AGE_13_17, 0.2,
            AgeBracket.AGE_18_24, 0.25,
            AgeBracket.AGE_25_34, 0.25,
            AgeBracket.AGE_35_44, 0.15,
            AgeBracket.AGE_45_54, 0.1,
            AgeBracket.AGE_55, 0.05);
    private static final Map<Gender, Double> GENDER_VALUES = Map.of(
            Gender.F, 0.55,
            Gender.M, 0.45);
    private static final Map<SubscriptionStatus, Double> SUBSCRIPTION_VALUES = Map.of(
            SubscriptionStatus.Y, 0.2,
            SubscriptionStatus.N, 0.05);

    private final Map<Category, Map<Category, List<Double>>> CATEGORY_VALUES = Map.of(
            Category.MUSIC,
            Map.of(
                    Category.MUSIC, List.of(0.25, 0.15, 0.1),
                    Category.BEAUTY, List.of(0.01, 0.01, 0.01),
                    Category.VIDEO_GAMES, List.of(0.03, 0.02, 0.01),
                    Category.ASMR, List.of(0.03, 0.02, 0.01),
                    Category.KIDS, List.of(0.02, 0.01, 0.01),
                    Category.SPORTS, List.of(0.02, 0.02, 0.01)));

    public ValuesConfig() {
    }

    public double getViewCountValue(long viewCount) {
        if (viewCount < 1000) {
            return 0.55;
        }
        if (viewCount < 5000) {
            return 0.85;
        }
        if (viewCount < 25000) {
            return 0.98;
        }
        if (viewCount < 100000) {
            return 1.0;
        }
        if (viewCount < 300000) {
            return 1.05;
        }
        if (viewCount < 1000000) {
            return 0.98;
        }
        if (viewCount < 5000000) {
            return 0.85;
        }
        if (viewCount < 20000000) {
            return 0.65;
        }
        return 0.5;
    }

    public double getNicheValue(Video video, State state) {
        double nicheValue = 1.0;
        boolean interestMatch = state.getRoundStats().getCurrentViewer().getInterests().contains(state.getCategory());
        boolean categoryMatch = state.getRoundStats().getCurrentVideo().getCategory().equals(state.getCategory());

        if (categoryMatch && interestMatch) {
            nicheValue = 1.3;
        } else if (categoryMatch) {
            nicheValue = 1.15;
        } else if (interestMatch) {
            nicheValue = 1.05;
        }

        long viewCount = video.getViewCount();
        if (viewCount < 100000) {
            nicheValue += 0.07;
        } else if (viewCount > 5000000) {
            nicheValue -= 0.1;
        }

        return Math.min(nicheValue, 1.45);
    }

    public Map<AgeBracket, Double> getAgeValueMap() {
        return AGE_VALUES;
    }

    public Map<Gender, Double> getGenderValueMap() {
        return GENDER_VALUES;
    }

    public Map<SubscriptionStatus, Double> getSubscriptionValueMap() {
        return SUBSCRIPTION_VALUES;
    }

    public double getBidCorrection() {
        return bidCorrection;
    }

    public void setBidCorrection(double bidCorrection) {
        this.bidCorrection = bidCorrection;
    }

    public Map<Category, Map<Category, List<Double>>> getTest() {
        return CATEGORY_VALUES;
    }

    public int getBaseBid() {
        return BASE_BID;
    }
}
