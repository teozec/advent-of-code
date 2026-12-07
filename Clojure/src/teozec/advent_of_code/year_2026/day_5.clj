(ns teozec.advent-of-code.year-2026.day-5
  (:require [clojure.string :as string]
            [clojure.math :as math]
            [clojure.edn :as edn]
            [clojure.math.combinatorics :as combo]))

(def filename "inputs/year_2026/day_5.txt")

(def input (slurp filename))

(defn append-digit [a]
  (fn [number] (+ (* 10 number) a)))

(defn multiply-digit [a]
  (fn [number] (* number a)))

(defn divide-digit [a]
  (fn [number] (int (math/floor (/ number a)))))

(defn replace-digit [a b]
  (fn [number]
    (edn/read-string (string/replace (str number)  (str a) (str b)))))

(defn octal []
  (fn [number]
    (edn/read-string (format "%o" number))))

(defn bksp []
  (divide-digit 10))

(defn parse-append [s]
  (->> s
       (re-seq #"\[(\d)\]")
       (mapv
        (fn [[_ a]] (append-digit (edn/read-string a))))))

(defn parse-multiply [s]
  (->> s
       (re-seq #"\[\*(\d)\]")
       (mapv
        (fn [[_ a]] (multiply-digit (edn/read-string a))))))

(defn parse-divide [s]
  (->> s
       (re-seq #"\[/(\d)\]")
       (mapv
        (fn [[_ a]] (divide-digit (edn/read-string a))))))

(defn parse-replace [s]
  (->> s
       (re-seq #"\[(\d)->(\d)\]")
       (mapv
        (fn [[_ a b]] (replace-digit (edn/read-string a) (edn/read-string b))))))

(defn parse-octal [s]
  (->> s
       (re-seq #"\[oct\]")
       (map (fn [_] (octal)))))

(defn parse-bksp [s]
  (->> s
       (re-seq #"\[bksp\]")
       (map (fn [_] (bksp)))))

(defn parse-input [input]
  (concat (parse-append input)
          (parse-multiply input)
          (parse-divide input)
          (parse-replace input)
          (parse-octal input)
          (parse-bksp input)))

(defn combinations [instructions]
  (concat
   (combo/selections instructions 1)
   (combo/selections instructions 2)
   (combo/selections instructions 3)))

(defn apply-instructions [n instructions]
  (reduce (fn [acc instruction] (instruction acc))
          n
          instructions))

(defn get-result-1 [input]
  (->>
   input
   (parse-input)
   (combinations)
   (map #(apply-instructions 0 %))
   (distinct)
   (apply +)))


(def result-1 (get-result-1 input))

(defn get-all-reachable-numbers-from [n instructions]
  (loop [previous []
         current [n]]
    (let [reached (concat previous current)
          next (->> current
                    (mapcat (fn [n] (map #(% n) instructions)))
                    (distinct)
                    (filter #(and (< % 10000)
                                  (not (some #{%} reached)))))]
      (if (empty? next)
        reached
        (recur reached next)))))

(defn get-result-2 [input]
  (->>
   input
   (parse-input)
   (get-all-reachable-numbers-from 0)
   (apply +)))

(def result-2 (get-result-2 input))
