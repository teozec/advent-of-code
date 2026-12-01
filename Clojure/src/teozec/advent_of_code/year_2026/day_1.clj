(ns teozec.advent-of-code.year-2026.day-1
  (:require [clojure.string :as string]
            [clojure.edn :as edn]))

(def filename "inputs/year_2026/day_1.txt")

(def input
  (->> filename
       (slurp)
       (string/split-lines)
       (map edn/read-string)))

(defn compare-by-count [x y]
  (> (count (val x)) (count (val y))))

(defn sort-by-count [input]
  (->> input
       (group-by identity)
       (sort compare-by-count)))

(defn get-result-1 [input]
  (->> input
       (sort-by-count)
       (map first)
       (take 3)
       (apply *)))

(defn get-result-2 [input]
  (->> input
       (sort-by-count)
       (reverse)
       (map first)
       (take 3)
       (apply *)))

(def result-1 (get-result-1 input))
(def result-2 (get-result-2 input))
