(ns teozec.advent-of-code.year-2026.day-7
  (:require [clojure.string :as string]
            [clojure.core.match :refer [match]]
            [clojure.math :as math]
            [clojure.edn :as edn]
            [clojure.math.combinatorics :as combo]))

(def filename "inputs/year_2026/day_7.txt")

(def input (slurp filename))
  
(defn parse-at [location]
  (when-let [match (re-find #"([A-Z]+) is at (\d+),(\d+)" location)]
       (let [[_ name x y] match]
         [(keyword name) [:at [(edn/read-string x) (edn/read-string y)]]])))
  
(defn parse-between [location]
  (when-let [match (re-find #"([A-Z]+) is between ([A-Z]+) and ([A-Z]+)" location)]
    (let [[_ name a b] match]
      [(keyword name) [:between (keyword a) (keyword b)]])))
  
(defn parse-from [location]
  (when-let [match (re-find #"([A-Z]+) is ([+-]\d+),([+-]\d+) from ([A-Z]+)" location)]
       (let [[_ name x y a] match]
         [(keyword name) [:from (keyword a) [(edn/read-string x) (edn/read-string y)]]])))
  
(defn parse-location [location]
  (if-let [at (parse-at location)]
    at
    (if-let [between (parse-between location)]
      between
      (if-let [from (parse-from location)]
        from
        nil))))

(defn parse-input [input]
  (->> input
       (string/split-lines)
       (map parse-location)
       (into (sorted-map))))

(defn midpoint [[x-a y-a] [x-b y-b]]
  [(/ (+ x-a x-b) 2)
   (/ (+ y-a y-b) 2)])

(defn displace [[x-a y-a] [x-dis y-dis]]
  [(+ x-a x-dis) (+ y-a y-dis)])

(defn resolved-at [name locations]
  (match (get locations name)
    [:at _]
    locations
    [:between a b]
    (let [resolved-a (resolved-at a locations)
          resolved-b (resolved-at b resolved-a)
          a-location (second (get resolved-b a))
          b-location (second (get resolved-b b))]
      (assoc resolved-b name [:at (midpoint a-location b-location)]))
    [:from a displacement]
    (let [resolved-a (resolved-at a locations)
          a-location (second (get resolved-a a))]
      (assoc resolved-a name [:at (displace a-location displacement)]))))

(defn get-result-1 [input]
  (apply format "%d,%d"
         (second
          (:SHOVEL 
           (->>
            input
            (parse-input)
            (resolved-at :SHOVEL))))))

(def result-1 (get-result-1 input))
