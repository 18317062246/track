package com.example.trackdemo.dao;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class TrackVisitDao {

    private final NamedParameterJdbcTemplate jdbc;

    public TrackVisitDao(NamedParameterJdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public ParentInfo findParentInfo(String parentTrackId) {
        //String sql = "SELECT root_staff_id, res_id FROM dbo.track_visit WHERE track_id = :trackId LIMIT 1";  mysql写法
        String sql = "SELECT TOP 1 root_staff_id, res_id FROM dbo.track_visit WHERE track_id = :trackId";
        Map<String, Object> p = new HashMap<String, Object>();
        p.put("trackId", parentTrackId);
        return jdbc.query(sql, p, rs -> {
            if (!rs.next()) return null;
            return new ParentInfo(rs.getString("root_staff_id"), rs.getString("res_id"));
        });
    }

    public int insert(String trackId, String parentTrackId, String resId,
                      String userId, String staffId, String rootStaffId) throws DuplicateKeyException {

        String sql = "INSERT INTO dbo.track_visit " +
                "(track_id, parent_track_id, res_id, user_id, staff_id, root_staff_id) " +
                "VALUES (:trackId, :parentTrackId, :resId, :userId, :staffId, :rootStaffId)";

        Map<String, Object> p = new HashMap<String, Object>();
        p.put("trackId", trackId);
        p.put("parentTrackId", blankToNull(parentTrackId));
        p.put("resId", resId);
        p.put("userId", blankToNull(userId));
        p.put("staffId", blankToNull(staffId));
        p.put("rootStaffId", rootStaffId);

        return jdbc.update(sql, p);
    }

    /**
     * 幂等补齐：只补齐 user_id/staff_id（库里为空才写），不覆盖 root_staff_id
     */
    public int updateNullableFields(String trackId, String userId, String staffId) {
        String sql = "UPDATE dbo.track_visit SET " +
                "user_id  = CASE WHEN user_id  IS NULL OR user_id  = '' THEN :userId  ELSE user_id  END, " +
                "staff_id = CASE WHEN staff_id IS NULL OR staff_id = '' THEN :staffId ELSE staff_id END " +
                "WHERE track_id = :trackId";

        Map<String, Object> p = new HashMap<String, Object>();
        p.put("trackId", trackId);
        p.put("userId", blankToNull(userId));
        p.put("staffId", blankToNull(staffId));
        return jdbc.update(sql, p);
    }

    private String blankToNull(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    public static class ParentInfo {
        private final String rootStaffId;
        private final String resId;

        public ParentInfo(String rootStaffId, String resId) {
            this.rootStaffId = rootStaffId;
            this.resId = resId;
        }

        public String getRootStaffId() { return rootStaffId; }
        public String getResId() { return resId; }
    }
}
