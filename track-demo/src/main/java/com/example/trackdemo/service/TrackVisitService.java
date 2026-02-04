package com.example.trackdemo.service;

import com.example.trackdemo.dao.TrackVisitDao;
import com.example.trackdemo.model.TrackVisitReq;
import com.example.trackdemo.model.TrackVisitResp;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TrackVisitService {

    private static final Logger log = LoggerFactory.getLogger(TrackVisitService.class);

    private final TrackVisitDao dao;

    public TrackVisitService(TrackVisitDao dao) {
        this.dao = dao;
    }

    @Transactional
    public TrackVisitResp record(TrackVisitReq req) {
        String trackId = trim(req.getTrackId());
        String parentTrackId = trim(req.getParentTrackId());
        String resId = trim(req.getResId());
        String userId = trim(req.getUserId());
        String staffId = trim(req.getStaffId());

        boolean hasParent = parentTrackId != null && !parentTrackId.isEmpty();

        // 规则 1：parent 为空时 staffId 必传
        if (!hasParent && (staffId == null || staffId.isEmpty())) {
            throw new IllegalArgumentException("当parentTrackId为空时，需要staffId");
        }

        // 规则 2 / 3：计算 rootStaffId
        String rootStaffId;
        if (!hasParent) {
            rootStaffId = staffId;
        } else {
            TrackVisitDao.ParentInfo parent = dao.findParentInfo(parentTrackId);
            if (parent == null || parent.getRootStaffId() == null || parent.getRootStaffId().trim().isEmpty()) {
                throw new IllegalArgumentException("parentTrackId 没找到或者无效: " + parentTrackId);
            }

            // 防串链：parent.resId 必须等于当前 resId（建议保留）
            if (!parent.getResId().equals(resId)) {
                throw new IllegalArgumentException("resId 跟parentTrackId 不匹配");
            }

            rootStaffId = parent.getRootStaffId();
        }

        // 落库（幂等）
        boolean created;
        try {
            dao.insert(trackId, parentTrackId, resId, userId, staffId, rootStaffId);
            created = true;
        } catch (DuplicateKeyException e) {
            created = false;
            dao.updateNullableFields(trackId, userId, staffId);
            log.info("[track] 重复 trackId={}, 执行幂等更新", trackId);
        }

        return new TrackVisitResp(trackId, rootStaffId, created);
    }

    private String trim(String s) {
        return s == null ? null : s.trim();
    }
}
