package com.example.trackdemo.model;

public class TrackVisitResp {
    private String trackId;
    private String rootStaffId;
    private boolean created;

    public TrackVisitResp() {}

    public TrackVisitResp(String trackId, String rootStaffId, boolean created) {
        this.trackId = trackId;
        this.rootStaffId = rootStaffId;
        this.created = created;
    }

    public String getTrackId() { return trackId; }
    public void setTrackId(String trackId) { this.trackId = trackId; }

    public String getRootStaffId() { return rootStaffId; }
    public void setRootStaffId(String rootStaffId) { this.rootStaffId = rootStaffId; }

    public boolean isCreated() { return created; }
    public void setCreated(boolean created) { this.created = created; }
}
