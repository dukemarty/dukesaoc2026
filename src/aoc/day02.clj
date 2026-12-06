(ns aoc.day02
  (:require [aoc.util_io :refer [read-line]]))


(def base-pattern "roygbv")
(def max-pattern (reverse "oygbvr"))

(def prog-test1
  (read-line "test/aoc/day02-test1.txt"))

(def prog-test2
  (read-line "test/aoc/day02-test2.txt"))

(def prog-test3
  (read-line "test/aoc/day02-test3.txt"))

(def prog-test4
  (read-line "test/aoc/day02-test4.txt"))

(def prog-test5
  (read-line "test/aoc/day02-test5.txt"))

(def prog-input
  (read-line "input/day02.txt"))


(defn create-distances [pattern]
  (let [p (str pattern pattern)
        l (count pattern)]
    (for [s (range l)]
      (let [start-pat (drop s p)] 
      (print (into {} (map-indexed (fn [i c] (vector (str (first start-pat) c) (if (> i 0) i 6))) (take l start-pat)))))
             )
    (apply merge (map (fn [s]
      (let [start-pat (drop s p)] 
                  (into {} (map-indexed (fn [i c] (vector (str (first start-pat) c) (if (> i 0) i 6))) (take l start-pat)))))
                   (range l)))
    
    )
  )


(defn part1 [input]
  (print "\n--- Part 1: Steps from program ---\n\n")
  (let [distances (create-distances base-pattern)
        prog (str "r" input)
        ]
    (print distances "\n")
    (for [p (map #(apply str %) (partition 2 1 input))]
      (print "Next: " p   "Distance: " (get distances p) "\n")
      )
    (print "Distance from prog: " (reduce + (map #(get distances %) (map #(apply str %) (partition 2 1 prog)))) "\n")
    )
  )
  

(defn hm [prev order freqs dists]
  (print "Prev: " prev "       /      Order: " order "\n")
  (let [curr (first order)
        rem (drop 1 order)] 
    (if (= (count order) 0) 
      0 
  (if (some? (get freqs curr))
  (let [f (get freqs curr)
        d (get dists (str prev curr))
        max-dist (count base-pattern)
        ]
    (print "Current: " curr "\n")
    (+ d (* (- f 1) max-dist) (hm curr rem freqs dists))
    )
  (hm prev rem freqs dists))
    )
  )
  )

(defn part2 [prog]
  (print "\n--- Part 2: Maximized length ---\n\n")
  (let [distances (create-distances base-pattern)
        prog-freqs (frequencies prog)
        ]
    (print "Program: " prog "\n")
    (print "Frequencies: " prog-freqs "\n")
    (print "Result: " (hm "r" max-pattern prog-freqs distances) "\n")
    )
  )

(defn solve []
  (print "--- Day 2: Fulminating Farmland ---\n")
  (part1 prog-input)
  (part2 prog-input)
  )
