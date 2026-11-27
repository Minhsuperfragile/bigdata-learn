# 0005 · Viết đúng mẫu max theo nhóm ngay lần đầu

- Ngày: 2026-11-27
- Bằng chứng: bài C bài 5 (Web log Q4) biên dịch được với Spark 3.5.3 và đạt 6/6 tiêu chí. Key ghép `Tuple2<Tuple2<String,String>,Integer>`, đổi key bằng `p._1._2` / `p._1._1` / `p._2`, rồi `reduceByKey((a,b) -> a._2 >= b._2 ? a : b)`.
- Thiếu sót: không có bước xuất kết quả (`best.saveAsTextFile(outputFile)` hoặc collect + println).
- Hệ quả: truy cập Tuple2 lồng nhau đã vững, không cần ôn thêm. Trong đề thi thử, nhắc người học kết thúc mỗi câu code bằng một action xuất kết quả.
