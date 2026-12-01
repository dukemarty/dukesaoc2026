(ns aoc.day01
  (:require [clojure.string :as str]))

(defn read-lines [path]
  (-> path
      slurp
      str/split-lines))

(defn read-longs [path]
  (->> path
       read-lines
       (mapv parse-long)))

(def numbers-test1
  (->> "test/aoc/day01-test1.txt"
       slurp
       str/split-lines
       (map parse-long)))

(def numbers-input
  (->> "input/day01.txt"
       slurp
       str/split-lines
       (map parse-long)))

(defn part1 [input]
  (print "\n--- Part 1: 3 Most Common ---\n\n")
  (let [freqs (frequencies input)
        sorted-freqs (sort-by val > freqs)
        most-common (take 3 sorted-freqs)
        res (apply * (map first most-common))]
    
    (print "The most common: " most-common "\n")
    (print "Product of the three most common numbers: " res "\n")
    )
  )


(defn part2 [input]
  (print "\n--- Part 2: 3 Least Common ---\n\n")
  (let [freqs (frequencies input)
        sorted-freqs (sort-by val < freqs)
        least-common (take 3 sorted-freqs)
        res (apply * (map first least-common))]    

    (print "The least common: " least-common "\n")
    (print "Product of the three lest common numbers: " res "\n")))

(defn solve []
  (print "--- Day 01: Dusty Shed ---\n")
  (part1 numbers-input)
  (part2 numbers-input))

