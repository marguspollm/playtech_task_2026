package model;

public class State {
    // Starting budget
    private long startingBucks = 10000000L;

    // Spent bucks
    private long spentBucks;

    // Total points accumulated across all auctions
    private long totalPoints;

    // Category chosen at start
    private Category category;

    // Bid statistics
    private final RoundStats roundStats = new RoundStats();

    // Configurable weights
    private final Weights weights = new Weights();

    // Tables for value scores
    private final ValuesConfig valuesConfig = new ValuesConfig();

    private int roundNo = 0;

    public State() {
    }

    public long getStartingBucks() {
        return startingBucks;
    }

    public void setStartingBucks(long startingBucks) {
        this.startingBucks = startingBucks;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public RoundStats getRoundStats() {
        return roundStats;
    }

    public Weights getWeights() {
        return weights;
    }

    public void addTotalPoints(long points) {
        this.totalPoints += points;
    }

    // Returns the minimum spend target: 30% of starting budget
    public long getMinSpendThreshold() {
        return (long) (startingBucks * 0.3);
    }

    public ValuesConfig getValuesConfig() {
        return valuesConfig;
    }

    public void addSpentBucks(long amount) {
        spentBucks += amount;
    }

    public long getSpentBucks() {
        return spentBucks;
    }

    public long getTotalPoints() {
        return totalPoints;
    }

    public int getRoundNo() {
        return roundNo;
    }

    public void plusRoundNo() {
        roundNo++;
    }
}
