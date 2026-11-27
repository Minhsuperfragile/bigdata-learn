# Big Data (Spark/Hadoop) Resources

## Knowledge
- [Slide giảng viên: 3-spark.pdf](materials/3-spark.pdf)
  Nguồn tin cậy nhất cho kỳ thi: đúng cú pháp và cách giải mà giảng viên dùng. Slide 14–15 (mapToPair/reduceByKey, WordCount), 16–21 (danh sách transformations/actions), 30–35 (bài Store giải 4 cách: join, Tuple2, lambda). Use for: mọi câu code.
- [Slide: 2-hadoop.pdf](materials/2-hadoop.pdf)
  HDFS (block, replication), MapReduce, YARN. Use for: câu lý thuyết HDFS/Hadoop.
- [Slide: 1-intro.pdf](materials/1-intro.pdf)
  3V/5V, divide & conquer, khi nào là "Big Data". Use for: câu HPC vs Big Data.
- [Slide: 4-streaming.pdf](materials/4-streaming.pdf), [5-storm.pdf](materials/5-storm.pdf)
  DStream = chuỗi RDD theo batch interval; Storm spouts/bolts/topology. Use for: câu Spark vs Spark Streaming.
- [Đề cũ: exam-2018.pdf](materials/exam-2018.pdf), [exam-2020.pdf](materials/exam-2020.pdf), [exercises.pdf](materials/exercises.pdf)
  Các dạng code đã ra: Bac (moyenne par étudiant / par matière), Web log (count, %, max, max par client), Store (total par produit, best-seller, nb de magasins). Use for: luyện đề.
- [Spark RDD Programming Guide (official, latest)](https://spark.apache.org/docs/latest/rdd-programming-guide.html)
  Tài liệu chính thức. Mục `#working-with-key-value-pairs`, `#transformations`, `#actions`, `#shuffle-operations`, `#understanding-closures`. Use for: kiểm chứng ngữ nghĩa API, câu hỏi về shuffle.
- [JavaPairRDD Javadoc (latest)](https://spark.apache.org/docs/latest/api/java/org/apache/spark/api/java/JavaPairRDD.html)
  Chữ ký chính xác của reduceByKey, mapValues, sortByKey, join, distinct. Use for: kiểm tra kiểu trả về.

## Wisdom (Communities)
- Bạn cùng lớp / nhóm ôn thi của khóa — nơi tốt nhất để so lời giải đề cũ (giảng viên chấm theo cách giải trên slide).
- [Stack Overflow — tag apache-spark](https://stackoverflow.com/questions/tagged/apache-spark)
  Use for: lỗi kiểu/cú pháp Java Spark cụ thể.

## Gaps
- Chưa có đáp án chính thức cho đề 2018/2020 — lời giải trong workspace dựa trên slide 30–35.
