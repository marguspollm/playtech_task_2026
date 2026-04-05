package model;

public class RoundStats {
    private int currentBid;
    private int currentMaxBid;

    private int wonBids = 0;
    private int lostBids = 0;

    private Video currentVideo;
    private Viewer currentViewer;

    public RoundStats() {
    }

    public int getCurrentBid() {
        return currentBid;
    }

    public void setCurrentBid(int currentBid) {
        this.currentBid = currentBid;
    }

    public int getCurrentMaxBid() {
        return currentMaxBid;
    }

    public void setCurrentMaxBid(int currentMaxBid) {
        this.currentMaxBid = currentMaxBid;
    }

    public void reset() {
        this.wonBids = 0;
        this.lostBids = 0;
    }

    public void addLoss() {
        lostBids++;
    }

    public void addWin() {
        wonBids++;
    }

    public int getWonBids() {
        return wonBids;
    }

    public int getLostBids() {
        return lostBids;
    }

    public Video getCurrentVideo() {
        return currentVideo;
    }

    public void setCurrentVideo(Video currentVideo) {
        this.currentVideo = currentVideo;
    }

    public Viewer getCurrentViewer() {
        return currentViewer;
    }

    public void setCurrentViewer(Viewer currentViewer) {
        this.currentViewer = currentViewer;
    }

}
