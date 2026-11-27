//MAIN
// Mock exam (lesson 7). data: "userId movieId minutes"; movies: "movieId genre"
String moviesFile = "movies.txt";
JavaRDD<String> movies = sc.textFile(moviesFile);

// P1: total viewing time per movie
JavaPairRDD<String, Integer> minutes = data
    .mapToPair(l -> new Tuple2<String, Integer>(l.split(" ")[1], Integer.parseInt(l.split(" ")[2])))
    .reduceByKey((a, b) -> a + b);
minutes.saveAsTextFile(outputFile);

// P2: number of distinct users per movie
JavaPairRDD<String, Integer> viewers = data
    .mapToPair(l -> new Tuple2<String, String>(l.split(" ")[1], l.split(" ")[0]))
    .distinct()
    .mapToPair(t -> new Tuple2<String, Integer>(t._1, 1))
    .reduceByKey((a, b) -> a + b);

// P3: movie watched by the largest number of distinct users
List<Tuple2<Integer, String>> top = viewers
    .mapToPair(t -> new Tuple2<Integer, String>(t._2, t._1))
    .sortByKey(false).take(1);
System.out.println(top.get(0)._2);

// P4: for each user, the movie with the longest total viewing time
JavaPairRDD<Tuple2<String, String>, Integer> um = data
    .mapToPair(l -> new Tuple2<Tuple2<String, String>, Integer>(
        new Tuple2<String, String>(l.split(" ")[0], l.split(" ")[1]), Integer.parseInt(l.split(" ")[2])))
    .reduceByKey((a, b) -> a + b);
JavaPairRDD<String, Tuple2<String, Integer>> favorite = um
    .mapToPair(t -> new Tuple2<String, Tuple2<String, Integer>>(t._1._1, new Tuple2<String, Integer>(t._1._2, t._2)))
    .reduceByKey((a, b) -> a._2 >= b._2 ? a : b);
favorite.saveAsTextFile(outputFile);

// P5: total viewing time per genre (join)
JavaPairRDD<String, String> genres = movies
    .mapToPair(l -> new Tuple2<String, String>(l.split(" ")[0], l.split(" ")[1]));
JavaPairRDD<String, Tuple2<Integer, String>> joined = minutes.join(genres);
JavaPairRDD<String, Integer> perGenre = joined
    .mapToPair(t -> new Tuple2<String, Integer>(t._2._2, t._2._1))
    .reduceByKey((a, b) -> a + b);
perGenre.saveAsTextFile(outputFile);
