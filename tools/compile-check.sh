#!/usr/bin/env bash
# Compile-check an exam-style Spark snippet (paper answer) against real Spark 3.5.3 jars.
# Usage: tools/compile-check.sh answer.java
#   The file holds exam code: optional top-level helper classes (e.g. PairFunction
#   implementations) first, then a line containing only `//MAIN`, then the body of
#   main. Without `//MAIN`, the whole file is treated as the body of main.
#   In scope inside main, as in the exam: JavaSparkContext sc, String inputFile,
#   String outputFile, JavaRDD<String> data (do not redeclare them).
set -euo pipefail
here="$(cd "$(dirname "$0")" && pwd)"
src="$1"; work="$(mktemp -d)"
if grep -q '^//MAIN' "$src"; then
  classes="$(sed '/^\/\/MAIN/,$d' "$src")"; body="$(sed '1,/^\/\/MAIN/d' "$src")"
else
  classes=""; body="$(cat "$src")"
fi
{
cat <<'J'
import org.apache.spark.SparkConf;
import org.apache.spark.api.java.*;
import org.apache.spark.api.java.function.*;
import scala.Tuple2;
import java.util.*;
J
echo "$classes"
cat <<'J'
public class Answer {
  public static void main(String[] args) {
    String inputFile = args[0], outputFile = args[1];
    JavaSparkContext sc = new JavaSparkContext(new SparkConf().setAppName("exam"));
    JavaRDD<String> data = sc.textFile(inputFile);
J
echo "$body"
echo "  }"; echo "}"
} > "$work/Answer.java"
if javac -proc:none -nowarn -cp "$here/jars/*" -d "$work" "$work/Answer.java" 2>"$work/err"; then
  echo "OK: biên dịch thành công."
else
  grep -v '^Note:' "$work/err"
  echo "--- (số dòng tính theo file đã bọc: $work/Answer.java)"
  exit 1
fi
