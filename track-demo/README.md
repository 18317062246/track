
## 规则
- trackId 必填
- resId 必填
- parentTrackId 可选
- userId 可选
- staffId 可选
- 当 parentTrackId 为空：staffId 必传；rootStaffId = staffId
- 当 parentTrackId 不为空：rootStaffId = parentTrackId 对应记录的 rootStaffId（DB 查）
- 额外做了一个强校验：parent.resId 必须等于当前 resId（防串链）

