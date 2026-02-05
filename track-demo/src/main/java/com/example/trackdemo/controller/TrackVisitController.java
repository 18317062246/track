package com.example.trackdemo.controller;

import com.example.trackdemo.model.TrackVisitReq;
import com.example.trackdemo.model.TrackVisitResp;
import com.example.trackdemo.service.TrackVisitService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/track")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
@Validated
public class TrackVisitController {

    private final TrackVisitService service;

    public TrackVisitController(TrackVisitService service) {
        this.service = service;
    }

    @PostMapping("/visit")
    public TrackVisitResp visit(@Valid @RequestBody TrackVisitReq req) {
        return service.record(req);
    }
}
