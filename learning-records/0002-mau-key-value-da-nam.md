# Đã nắm mẫu mapToPair + reduceByKey; bị bẫy trùng tên biến `sc`

Ngày 2026-11-25, người học tự viết bài C của bài 1 (doanh thu mỗi cửa hàng): chọn đúng key (cột 0), đúng value (`Integer.parseInt(...[3])`), đúng kiểu `JavaPairRDD<String, Integer>` và `Tuple2`, đúng `reduceByKey((a,b) -> a + b)`. Chỉ có một lỗi: đặt tên biến kết quả là `sc`, trùng với `JavaSparkContext sc` của đề, nên không biên dịch được (đã kiểm bằng `tools/compile-check.sh`).

**Evidence**: code dán trong chat, đúng 5/6 tiêu chí, lỗi duy nhất là biên dịch.

**Implications**: Không cần dạy lại mẫu 1. Khi chấm, luôn kiểm tra tên biến có trùng `sc`/`data` không. Người học có thể đã chọn tên `sc` theo nghĩa "store count", nên nhắc thói quen đặt tên theo nghĩa nhưng tránh tên có sẵn. Chuyển sang bài 2 (trung bình, Tuple2 lồng nhau, PairFunction dạng class).
