// Lesson 7 bonus (Spark Streaming). Compile: javac -proc:none -cp "tools/jars/*" -d /tmp/out tools/samples/0007-stream.java (needs spark-streaming jar)
import org.apache.spark.SparkConf;
import org.apache.spark.streaming.*;
import org.apache.spark.streaming.api.java.*;
import scala.Tuple2;
class Stream {
  public static void main(String[] args) throws Exception {
    SparkConf conf = new SparkConf().setAppName("exam");
    JavaStreamingContext ssc = new JavaStreamingContext(conf, Durations.minutes(1));
    JavaReceiverInputDStream<String> lines = ssc.socketTextStream("localhost", 9999);
    JavaPairDStream<String, Integer> pm = lines
        .mapToPair(l -> new Tuple2<String, Integer>(l.split(" ")[1], Integer.parseInt(l.split(" ")[2])));
    JavaPairDStream<String, Integer> lastHour = pm
        .reduceByKeyAndWindow((a, b) -> a + b, Durations.minutes(60), Durations.minutes(1));
    lastHour.print();
    ssc.start();
    ssc.awaitTermination();
  }
}
