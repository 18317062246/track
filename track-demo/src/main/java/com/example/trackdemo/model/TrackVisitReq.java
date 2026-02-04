package com.example.trackdemo.model;

import javax.validation.constraints.NotBlank;

public class TrackVisitReq {

    @NotBlank(message = "trackId required")
    private String trackId;        // required

    private String parentTrackId;  // optional

    @NotBlank(message = "resId required")
    private String resId;          // required

    private String userId;         // optional
    private String staffId;        // optional

    public String getTrackId() { return trackId; }
    public void setTrackId(String trackId) { this.trackId = trackId; }

    public String getParentTrackId() { return parentTrackId; }
    public void setParentTrackId(String parentTrackId) { this.parentTrackId = parentTrackId; }

    public String getResId() { return resId; }
    public void setResId(String resId) { this.resId = resId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getStaffId() { return staffId; }
    public void setStaffId(String staffId) { this.staffId = staffId; }
}
