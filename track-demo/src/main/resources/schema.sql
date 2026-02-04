-- MySQL schema
CREATE TABLE IF NOT EXISTS dbo.track_visit (
  track_id        VARCHAR(64)  NOT NULL PRIMARY KEY,
  parent_track_id VARCHAR(64)  NULL,
  res_id          VARCHAR(64)  NOT NULL,
  user_id         VARCHAR(64)  NULL,
  staff_id        VARCHAR(64)  NULL,
  root_staff_id   VARCHAR(64)  NOT NULL,
  created_at      DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,

  KEY idx_parent_track_id (parent_track_id),
  KEY idx_res_id_created_at (res_id, created_at),
  KEY idx_root_staff_created_at (root_staff_id, created_at),
  KEY idx_user_id_created_at (user_id, created_at)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;


