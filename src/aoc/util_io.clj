(ns aoc.util_io 
  (:require
    [clojure.string :as str]))

(defn read-line [path]
  (-> path
      slurp))

(defn read-lines [path]
  (-> path
      slurp
      str/split-lines))

(defn read-longs [path]
  (->> path
       read-lines
       (mapv parse-long)))
