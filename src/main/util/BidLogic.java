package util;

import model.State;
import model.ValuesConfig;
import model.Video;
import model.Viewer;

import java.util.Collections;
import java.util.List;

public class BidLogic {

    // Update the bid correction multiplier after 100-round summary
    public static void updateBidCorrection(int points, long spentBucks, State state) {
        double bidCorrection = state.getValuesConfig().getBidCorrection();

        double progress = (double) state.getRoundNo() / 1000000;
        double expectedSpending = progress * state.getMinSpendThreshold() * 1.2;

        if (state.getSpentBucks() < expectedSpending) {
            bidCorrection *= 1.1;
        } else if (state.getSpentBucks() > expectedSpending) {
            bidCorrection *= 0.95;
        }

        double winRate = calculateWinPercent(state);
        if (winRate < 0.1) {
            bidCorrection *= 1.05;
        } else if (winRate < 0.25) {
            bidCorrection *= 1.01;
        }

        double score = Math.max(1, (double) points) / Math.max(spentBucks, 1);
        if (score < 0.4) {
            bidCorrection *= 0.95;
        } else if (score < 0.6) {
            bidCorrection *= 0.98;
        } else if (score > 0.7) {
            bidCorrection *= 1.02;
        }

        bidCorrection = Math.clamp(bidCorrection, 0.3, 5.0);
        state.getValuesConfig().setBidCorrection(bidCorrection);
    }

    // Calculate starting and max bid for current auction
    public static void getAuctionBids(State state) {
        double score = getScore(state);

        if (score < 0.351) {
            state.getRoundStats().setCurrentBid(1);
            state.getRoundStats().setCurrentMaxBid(1);
            return;
        }

        int maxBid = (int) getMaxBid(state, score);
        int startBid = getStartBid(score, maxBid);

        state.getRoundStats().setCurrentBid(startBid);
        state.getRoundStats().setCurrentMaxBid(maxBid);
    }

    private static int getStartBid(double score, int maxBid) {
        int startBid = (int) Math.max(maxBid * 0.1, 1);

        if (score > 1.0) {
            startBid = (int) Math.max(maxBid * 0.3, 2);
        } else if (score > 0.8) {
            startBid = (int) Math.max(maxBid * 0.2, 2);
        }

        return Math.min(startBid, maxBid);
    }

    // Calculate overall quality score
    private static double getScore(State state) {
        Video video = state.getRoundStats().getCurrentVideo();
        Viewer viewer = state.getRoundStats().getCurrentViewer();
        ValuesConfig valuesConfig = state.getValuesConfig();

        // 1. Category relevance
        double categoryScore = getCategoryScore(state, video, viewer);

        // 2. Engagement
        double engagement = (double) video.getCommentCount() / Math.max(video.getViewCount(), 1);
        double normalizedEngagement = Math.min(engagement * 10.0, 1.0);

        // 3. View count
        double viewScore = valuesConfig.getViewCountValue(video.getViewCount());

        // 4. Demographic fit - subscriber, gender, age
        double subscriberScore = valuesConfig.getSubscriptionValueMap().getOrDefault(viewer.getSubscribed(), 0.0);
        double genderScore = valuesConfig.getGenderValueMap().getOrDefault(viewer.getGender(), 0.0);
        double ageScore = valuesConfig.getAgeValueMap().getOrDefault(viewer.getAge(), 0.0);

        // 5. Weighted combination
        double score = state.getWeights().getCategoryWeight() * categoryScore +
                state.getWeights().getEngagementWeight() * normalizedEngagement +
                state.getWeights().getViewWeight() * viewScore +
                state.getWeights().getSubscriberWeight() * subscriberScore +
                state.getWeights().getGenderWeight() * genderScore +
                state.getWeights().getAgeWeight() * ageScore;

        // 6. Niche score
        double nicheScore = valuesConfig.getNicheValue(video, state);
        score *= nicheScore;

        return score;
    }

    private static double getCategoryScore(State state, Video video, Viewer viewer) {
        double categoryScore = 0;
        boolean isAdCategoryMatch = video.getCategory().equals(state.getCategory());
        boolean isViewerInterestedInAdCategory = viewer.getInterests().contains(state.getCategory());
        boolean isViewerInterestedInVideoCategory = viewer.getInterests().contains(video.getCategory());

        if (isAdCategoryMatch) {
            // Ad matches video category
            categoryScore += 1.0;
        }
        if (isViewerInterestedInAdCategory) {
            // Viewer likes ad category
            int viewerInterestIndex = viewer.getInterests().indexOf(state.getCategory());
            List<Double> list = state.getValuesConfig()
                    .getTest()
                    .getOrDefault(state.getCategory(), Collections.emptyMap())
                    .getOrDefault(state.getCategory(), List.of());
            categoryScore += list.size() > viewerInterestIndex ? list.get(viewerInterestIndex) * 2 : 0;
        }
        if (isViewerInterestedInVideoCategory) {
            // Viewer interested in video content
            int viewerInterestIndex = viewer.getInterests().indexOf(video.getCategory());
            List<Double> list = state.getValuesConfig()
                    .getTest()
                    .getOrDefault(state.getCategory(), Collections.emptyMap())
                    .getOrDefault(video.getCategory(), List.of());
            categoryScore += list.size() > viewerInterestIndex ? list.get(viewerInterestIndex) : 0;
        }
        return categoryScore;
    }

    // Calculate max bid
    private static double getMaxBid(State state, double score) {
        double baseBid = state.getValuesConfig().getBaseBid();
        baseBid *= state.getValuesConfig().getBidCorrection();

        double maxBid = baseBid * score;

        if (score > 1.0) {
            maxBid *= 1.5;
        } else if (score > 0.85) {
            maxBid *= 1.3;
        } else if (score > 0.75) {
            maxBid *= 1.15;
        } else if (score > 0.5) {
            maxBid *= 1.05;
        } else {
            maxBid *= 0.95;
        }

        long remainingBucks = state.getStartingBucks() - state.getSpentBucks();
        if (maxBid > remainingBucks) {
            maxBid = (int) Math.max(1, remainingBucks);
        }
        if (maxBid < 1) {
            maxBid = 1;
        }

        return maxBid;
    }

    // Calculate win rate
    private static double calculateWinPercent(State state) {
        int total = state.getRoundStats().getWonBids() + state.getRoundStats().getLostBids();
        return total == 0 ? 0.0 : (double) state.getRoundStats().getWonBids() / total;
    }
}
