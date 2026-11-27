# Mission: Qua môn Big Data (Daniel Hagimont, ENSEEIHT)

## Why
Thi môn Big Data trong vòng 1 tuần (từ 2026-11-23). Đề thi trên giấy, 1h–1h30, được mang tài liệu, gồm ~10 điểm câu hỏi lý thuyết ngắn và ~10 điểm viết chương trình **Spark Java (RDD)**. Mục tiêu là qua môn, và lấy trọn phần code vì các dạng đề lặp lại qua các năm.

## Success looks like
- Tự viết trên giấy, không nhìn tài liệu, chương trình Spark cho các dạng đề cũ: đếm/tổng theo key, trung bình theo key, phần tử lớn nhất (sortByKey + take), đếm phần tử khác nhau (distinct), phần trăm, "max theo nhóm".
- Viết đúng `PairFunction` dạng class và dạng lambda, đúng kiểu `JavaPairRDD<K, V>` và `Tuple2`.
- Trả lời ngắn gọn bằng tiếng Anh các câu lý thuyết kiểu đề 2020: HPC vs cluster Big Data, replication trong HDFS, partition, map vs reduceByKey (shuffle/mạng), Spark vs Spark Streaming, scalability.
- Làm trọn một đề thi thử trong 1h.

## Constraints
- Chỉ còn ~7 ngày; bắt đầu từ số 0 về viết code Spark.
- Thi bằng **tiếng Anh** (đề cũ bản tiếng Pháp chỉ để tham khảo dạng bài); bài học giải thích bằng tiếng Việt, đề bài và câu trả lời mẫu bằng tiếng Anh.
- Thi viết tay: cần nhớ cú pháp, không có compiler.

## Out of scope
- Phần Cloud (VM, AWS, consolidation) của đề 2018 — trừ khi người học yêu cầu.
- Cài đặt/vận hành cluster, Spark SQL/DataFrame, MLlib, tối ưu hiệu năng thực tế.
