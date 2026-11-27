# Notes

## Người học
- Thi trong 1 tuần (từ 2026-11-23). Bắt đầu từ 0 về viết code Spark (chỉ mới chạy WordCount có sẵn).
- Thi bằng TIẾNG ANH (báo ngày 2026-11-26). Giải thích bằng tiếng Việt; mọi đề bài, câu trả lời mẫu, tên biến bằng tiếng Anh. KHÔNG dùng tiếng Pháp. Dùng wording của exercises.pdf (bản tiếng Anh).
- Máy: Linux, có Java 25 + Docker, KHÔNG có Maven → bài tập làm trong trình duyệt (thi viết tay nên ổn).

## Lộ trình cấp tốc (mỗi bài ~20–30 phút)
1. mapToPair + reduceByKey: đếm / tổng theo key — Web log Q1, Store Q1, đề 2020 Q1
2. Trung bình theo key: Tuple2(sum, count) + mapValues — Bac Q1/Q2, đề 2018
3. Lớn nhất: đảo cặp (swap) + sortByKey(false) + take(1) — Store Q2, Web log Q3, đề 2020 Q2
4. distinct() để đếm số phần tử khác nhau + phần trăm — Store Q3, Web log Q2, đề 2020 Q3
5. Đổi key: ((page, client), 1) → (client, (page, total)) → reduceByKey giữ max — Web log Q4
6. Lý thuyết: HDFS, MapReduce, partition, shuffle, streaming, Storm (theo 6 câu đề 2020)
7. Đề thi thử 1h có chấm

## Quy ước
- Đề 2020 ghi format bằng dấu phẩy nhưng bảo dùng `split(" ")` → trong bài làm, theo đúng chỉ dẫn `split(" ")` của đề.
- Viết kiểu tường minh `new Tuple2<String, Integer>(...)` như slide giảng viên (an toàn khi viết tay).

## Công cụ chấm
- `tools/compile-check.sh answer.java` biên dịch code bài làm với jar Spark 3.5.3 thật (`tools/jars/`, đã gitignore). Trong scope có sẵn `sc`, `data`, `inputFile`, `outputFile`. Đặt class PairFunction trước dòng `//MAIN`. Dùng nó mỗi khi người học dán code vào để chấm.

## Tiến độ
- 2026-11-25: xong bài 1 (bài C gần đúng hoàn toàn, chỉ trùng tên `sc`). Đã gửi bài 2.
- 2026-11-26: người học báo thi bằng tiếng Anh → đã đổi toàn bộ đề/câu mẫu trong bài 1–2 và cheat sheet sang tiếng Anh. Đã gửi bài 3 (swap + sortByKey(false) + take(1), transformation vs action). Chưa nộp bài C của bài 2.
- `node tools/test-lesson.js lessons/*.html` tự kiểm tra đáp án mẫu khớp bộ chấm; code mẫu của bài đặt ở `tools/samples/` và biên dịch bằng compile-check.
- 2026-11-26: đã giải thích Tuple2 `._1/._2` (đếm từ 1) và mảng `[0]` (đếm từ 0). Đã gửi bài 4 (distinct, count + phần trăm). Người học vẫn chưa nộp bài C của bài 2/3/4: nhắc nhẹ, vì retrieval là thứ giữ kiến thức.
- 2026-11-26: đã gửi bài 5 (key ghép, đổi key, reduceByKey giữ max). Còn lại: bài 6 lý thuyết; `join` (slide 31, 35) chưa dạy, nên có một câu trong đề thi thử hoặc một bài ngắn. Vẫn chưa có bài C nào của bài 2–5.
- 2026-11-26: chấm bài C bài 4: biên dịch được, swap/sort/take đúng, nhưng dùng distinct sai chỗ (xem LR 0004). Đã sửa bộ chấm bài 4 để chấp nhận cách tính % bằng mapToPair.
- 2026-11-27: chấm bài C bài 5: đạt 6/6 tiêu chí, biên dịch được, đúng cả key ghép lẫn đổi key (LR 0005). Chỉ thiếu dòng xuất kết quả (saveAsTextFile/println). Đã gửi bài 6 (lý thuyết: 6 câu đề 2020 với câu mẫu tiếng Anh, bảng câu có thể ra, 3 bài viết từ trí nhớ). Cheat sheet có thêm card lý thuyết. Còn lại: bài 7 thi thử; trong đó nên có join, một câu Streaming (reduceByKeyAndWindow, slide 16–17 của streaming) và một cặp câu "accesses" vs "distinct".
- 2026-11-27: đã gửi bài 7 (đề thi thử 1h, 20 điểm: T1–T6 lý thuyết, P1–P5 code trên dữ liệu viewing sessions, P5 dùng join, bonus Streaming reduceByKeyAndWindow). Lời giải ở `tools/samples/0007.java` và `0007-stream.java`, đã biên dịch (tải thêm spark-streaming_2.13-3.5.3.jar vào tools/jars/). Cheat sheet có thêm mẫu 7 (join) và card Streaming. Lộ trình 7 bài đã xong; tiếp theo là chấm đề thử, rồi nếu cần thì ra đề thử thứ hai nhắm vào phần yếu.
