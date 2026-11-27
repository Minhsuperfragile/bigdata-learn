# Dùng distinct() khi đề hỏi số lượt (đếm mọi dòng)

Ngày 2026-11-26, ở bài C của bài 4 (Web log Q1+Q2+Q3), người học thêm `pairs.distinct()` trên cặp (pageId, clientIP) trước khi đếm. Kết quả là chương trình đếm số client khác nhau của mỗi trang chứ không phải số lượt truy cập, và `total` thành số cặp (page, client) khác nhau. Trên một ví dụ nhỏ, chương trình in ra sai trang. Mọi thứ khác đều đúng: swap, `sortByKey(false)`, `take(1).get(0)._2`, `100.0 * c._2 / total`, `count()` là action, tính phần trăm bằng `mapToPair` thay cho `mapValues` (vẫn đúng).

**Evidence**: code dán trong chat; biên dịch được nhưng sai nghĩa.

**Implications**: Người học áp mẫu vừa học (distinct) theo phản xạ. Đề thi thử cần trộn câu "number of accesses" với câu "number of distinct …" để luyện phân biệt. Quy tắc dạy lại: chỉ dùng distinct khi đề nói "distinct / different / number of stores where…", tức đếm số *thứ khác nhau*, không phải số *lần*. Mẫu 1 (bài 1) và mẫu 3 (bài 3) đã vững.
