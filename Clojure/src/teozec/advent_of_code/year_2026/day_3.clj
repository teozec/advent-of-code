(ns teozec.advent-of-code.year-2026.day-3
  (:require [clojure.string :as string]
            [clojure.math.combinatorics :as combo]))

(def filename "inputs/year_2026/day_3.txt")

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


(defn to-position-grid [grid]
  (map-indexed
   (fn [row cols]
     (keep-indexed
      (fn [col char]
        (when (tree? char) [row col]))
      cols))
   grid))

(defn get-tree-positions [raw-input]
  (->> raw-input
       (string/split-lines)
       (to-position-grid)
       (apply concat)))

(defn remaining-vertices [[row-1 col-1] [row-2 col-2]]
  (let [d-row (- row-2 row-1)
        d-col (- col-2 col-1)]
    [[(+ row-1 d-col) (- col-1 d-row)]
     [(+ row-2 d-col) (- col-2 d-row)]]))

(defn find-all-possible-top-sides [[first-vertex-row first-vertex-col] trees]
  (filter
   (fn [[row col]]
     (and (>= row first-vertex-row)
          (> col first-vertex-col)))
   trees))

(defn get-square-number [first-vertex trees]
  (->> trees
       (find-all-possible-top-sides first-vertex)
       (map #(remaining-vertices first-vertex %))
       (filter (fn [[v1 v2]] (and (some #{v1} trees) (some #{v2} trees))))
       (count)))

(defn get-all-rotated-square-number [trees]
  (->> trees
       (map #(get-square-number % trees))
       (apply +)))

(defn get-result-2 [raw-input]
  (get-all-rotated-square-number (get-tree-positions raw-input)))

(def result-2 (get-result-2 raw-input))
