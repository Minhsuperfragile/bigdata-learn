// Lesson 5 reference code: Web log Q4, for each client the most accessed page
JavaPairRDD<Tuple2<String, String>, Integer> pc = data.mapToPair(l ->
    new Tuple2<Tuple2<String, String>, Integer>(
        new Tuple2<String, String>(l.split(" ")[0], l.split(" ")[1]), 1));
JavaPairRDD<Tuple2<String, String>, Integer> pcCount = pc.reduceByKey((a, b) -> a + b);
JavaPairRDD<String, Tuple2<String, Integer>> byClient = pcCount.mapToPair(t ->
    new Tuple2<String, Tuple2<String, Integer>>(t._1._2,
        new Tuple2<String, Integer>(t._1._1, t._2)));
JavaPairRDD<String, Tuple2<String, Integer>> best =
    byClient.reduceByKey((a, b) -> a._2 >= b._2 ? a : b);
best.saveAsTextFile(outputFile);

// transfer: for each store, the product with the highest number of items sold
JavaPairRDD<String, Tuple2<String, Integer>> bestPerStore = data
    .mapToPair(l -> new Tuple2<Tuple2<String, String>, Integer>(
        new Tuple2<String, String>(l.split(" ")[0], l.split(" ")[1]),
        Integer.parseInt(l.split(" ")[2])))
    .reduceByKey((a, b) -> a + b)
    .mapToPair(t -> new Tuple2<String, Tuple2<String, Integer>>(t._1._1,
        new Tuple2<String, Integer>(t._1._2, t._2)))
    .reduceByKey((a, b) -> a._2 >= b._2 ? a : b);
for (Tuple2<String, Tuple2<String, Integer>> r : best.collect())
    System.out.println(r._1 + " -> " + r._2._1);
