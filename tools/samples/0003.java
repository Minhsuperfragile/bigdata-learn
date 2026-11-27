// Lesson 3 reference code (compiled by tools/compile-check.sh)
JavaPairRDD<String, Integer> sold = data.mapToPair(l ->
    new Tuple2<String, Integer>(l.split(" ")[1], Integer.parseInt(l.split(" ")[2])));
JavaPairRDD<String, Integer> total = sold.reduceByKey((a, b) -> a + b);

JavaPairRDD<Integer, String> swapped = total.mapToPair(t -> new Tuple2<Integer, String>(t._2, t._1));
JavaPairRDD<Integer, String> sorted = swapped.sortByKey(false);
List<Tuple2<Integer, String>> top = sorted.take(1);
System.out.println("Best-selling product: " + top.get(0)._2);

Tuple2<Integer, String> first = sorted.first();
System.out.println(first._2);

Tuple2<String, Integer> best = total.reduce((a, b) -> a._2 >= b._2 ? a : b);
System.out.println(best._1);

// write exercise solution: page with most accesses
JavaPairRDD<String, Integer> counts = data.mapToPair(l -> new Tuple2<String, Integer>(l.split(" ")[0], 1))
    .reduceByKey((a, b) -> a + b);
List<Tuple2<Integer, String>> topPage = counts
    .mapToPair(t -> new Tuple2<Integer, String>(t._2, t._1))
    .sortByKey(false)
    .take(1);
System.out.println("Most accessed page: " + topPage.get(0)._2);
