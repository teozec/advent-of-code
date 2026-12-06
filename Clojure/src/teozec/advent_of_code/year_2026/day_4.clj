(ns teozec.advent-of-code.year-2026.day-4
  (:require [clojure.string :as string]
            [clojure.math.combinatorics :as combo]))

(def filename "inputs/year_2026/day_4.txt")

(def input (slurp filename))

(defn same-instructions? [x y]
  (cond
    (empty? x) true
    (or (= (first x) \?)
        (= (first y) \?)
        (= (first x) (first y)))
    (recur (rest x) (rest y))
    :else false))

(defn patterns [n s]
  (partition n n (repeat \?) s))

(defn printable-with-n-instructions? [n s]
  (let [p (patterns n s)
        pairs (combo/combinations p 2)]
    (every? #(same-instructions? (first %) (second %)) pairs)))

(defn min-n-instructions [s]
  (first (filter #(printable-with-n-instructions? % s) (range 1 (inc (count s))))))

(defn total-instructions [codes]
  (->> codes
       (map min-n-instructions)
       (apply +)))

(defn get-result-1 [input]
  (total-instructions (string/split-lines input)))

(defn get-result-2 [input]
  (min-n-instructions (string/join (string/split-lines input))))

(def result-1 (get-result-1 input))
(def result-2 (get-result-2 input))
