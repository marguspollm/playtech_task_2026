package util;

import model.State;

import static util.BidLogic.updateBidCorrection;

public class ResponseHandler {
    public static boolean isBidResponse(char firstChar) {
        return firstChar == 'W' || firstChar == 'L';
    }

    public static boolean isRoundSummaryResponse(char firstChar) {
        return firstChar == 'S';
    }

    public static void bidResponse(String input, State state) {
        char firstLetter = input.charAt(0);
        switch (firstLetter) {
            case 'L' -> handleLoss(state);
            case 'W' -> handleWin(input, state);

        }
    }

    public static void handleSummary(String input, State state) {
        int firstSpaceIndex = input.indexOf(" ");
        int lastSpaceIndex = input.lastIndexOf(" ");

        String responsePoints = input.substring(firstSpaceIndex + 1, lastSpaceIndex);
        String responseSpentBucks = input.substring(lastSpaceIndex + 1);

        long points = Long.parseLong(responsePoints);
        long spentBucks = Long.parseLong(responseSpentBucks);

        updateBidCorrection((int) points, spentBucks, state);

        state.addTotalPoints(points);
        state.getRoundStats().reset();
    }

    private static void handleWin(String input, State state) {
        long bucksSpent = getBucksSpent(input);

        state.getRoundStats().addWin();
        state.addSpentBucks(bucksSpent);
    }

    private static void handleLoss(State state) {
        state.getRoundStats().addLoss();

    }

    private static long getBucksSpent(String input) {
        int spaceIndex = input.indexOf(" ");
        return Long.parseLong(input.substring(spaceIndex + 1));
    }

}