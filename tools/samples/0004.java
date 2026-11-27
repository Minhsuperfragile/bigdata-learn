// Lesson 4 reference code (compiled by tools/compile-check.sh)
// 2020 Q3 / Store Q3: for each product, number of stores where it is sold
JavaPairRDD<String, String> ps = data.mapToPair(l ->
    new Tuple2<String, String>(l.split(" ")[1], l.split(" ")[0]));
JavaPairRDD<String, String> uniq = ps.distinct();
JavaPairRDD<String, Integer> ones = uniq.mapToPair(t -> new Tuple2<String, Integer>(t._1, 1));
JavaPairRDD<String, Integer> nbStores = ones.reduceByKey((a, b) -> a + b);
JavaPairRDD<String, Integer> ones2 = uniq.mapValues(s -> 1);
Map<String, Long> nbStores2 = uniq.countByKey();

// Web log Q2: percentage of accesses per page
JavaPairRDD<String, Integer> counts = data.mapToPair(l -> new Tuple2<String, Integer>(l.split(" ")[0], 1))
    .reduceByKey((a, b) -> a + b);
long total = data.count();
JavaPairRDD<String, Double> pct = counts.mapValues(c -> 100.0 * c / total);

// Web log Q3: page with the highest percentage
List<Tuple2<Double, String>> top = pct
    .mapToPair(t -> new Tuple2<Double, String>(t._2, t._1))
    .sortByKey(false)
    .take(1);
System.out.println("Page with highest percentage: " + top.get(0)._2);
