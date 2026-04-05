import model.Category;
import model.State;
import model.Video;
import model.Viewer;
import util.BidLogic;
import util.Parser;
import util.ResponseHandler;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {

    // Set advertising category
    private static final Category category = Category.MUSIC;
    private static final State state = new State();

    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        // Override starting budget if given
        setBucksFromCommandline(args.length != 0, args);

        // Set ad category
        setCategory();

        while (true) {
            try {
                String input = reader.readLine();

                if (input == null) {
                    break;
                }

                input = input.trim();
                if (input.isEmpty()) {
                    continue;
                }

                // Response is 100-round summary
                if (ResponseHandler.isRoundSummaryResponse(input.charAt(0))) {
                    ResponseHandler.handleSummary(input, state);
                    continue;
                }

                // Response is win or lose
                if (ResponseHandler.isBidResponse(input.charAt(0))) {
                    ResponseHandler.bidResponse(input, state);
                    continue;
                }

                // Otherwise response is new auction
                Video video = Parser.videoParser(input);
                Viewer viewer = Parser.viewerParser(input);
                state.getRoundStats().setCurrentVideo(video);
                state.getRoundStats().setCurrentViewer(viewer);

                // Get starting bid and max bid
                BidLogic.getAuctionBids(state);

                // Reply start and max bids
                System.out.println(
                        state.getRoundStats().getCurrentBid() + " " + state.getRoundStats().getCurrentMaxBid());
                state.plusRoundNo();

            } catch (Exception ignored) {
                // Ignore malformed input
            }
        }
    }

    // Send ad category choice
    private static void setCategory() {
        state.setCategory(category);
        System.out.println(category.label);
    }

    // Override starting budget if given
    private static void setBucksFromCommandline(boolean length, String[] args) {
        if (length) {
            try {
                var cmdLineBucks = Long.parseLong(args[0]);
                if (cmdLineBucks > 0) {
                    state.setStartingBucks(cmdLineBucks);
                }
            } catch (NumberFormatException ignored) {
                // Invalid arg, use default
            }
        }
    }
}