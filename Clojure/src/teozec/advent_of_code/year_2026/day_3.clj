(ns teozec.advent-of-code.year-2026.day-3
  (:require [clojure.string :as string]
            [clojure.math :as math]
            [clojure.math.combinatorics :as combo]))

(def filename "inputs/year_2026/day_3.txt")

(def test-input "#..#\n.##.\n.##.\n#..#\n")
(def raw-input (slurp filename))

(defn find-pairs [row]
  (combo/combinations row 2))

(defn tree? [char]
  (= char \#))

(defn keep-indexed-trees [row]
  (keep-indexed
   (fn [index char]
     (when (tree? char) index))
   row))

(defn get-table [raw-input]
  (->> raw-input
       (string/split-lines)
       (map keep-indexed-trees)
       (map find-pairs)))

(defn get-tree-positions [raw-input]
  (->> raw-input
       (string/split-lines)
       (map keep-indexed-trees)))


(defn side-length [pair]
  (- (second pair) (first pair)))

(defn is-square-in-first-row [pair table]
  (some #{pair} (nth table (side-length pair) '())))

(defn find-squares-in-first-row [table]
  (filter #(is-square-in-first-row % table) (first table)))

(defn count-squares [table]
  (loop [acc 0
         remaining table]
    (if (not (seq remaining))
      acc
      (recur (+ acc (count (find-squares-in-first-row remaining)))
             (rest remaining)))))

(defn get-result-1 [raw-input]
  (count-squares (get-table raw-input)))

(def result-1 (get-result-1 raw-input))
