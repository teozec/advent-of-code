(ns teozec.advent-of-code.year-2026.day-8
  (:require [clojure.string :as string]
            [clojure.math :as math]
            [clojure.edn :as edn]))

(def filename "inputs/year_2026/day_8.txt")

(def input (slurp filename))

(defn parse-input [input]
  (let [lines (string/split-lines input)
        seed-line (nth lines 0)
        start-line (nth lines 1)
        length-line (nth lines 2)]
    {:initial-seed (into [] (second (re-find #"Seed: ([a-z]+)" seed-line)))
     :start (edn/read-string (second (re-find #"Password start: (\d+)" start-line)))
     :length (edn/read-string (second (re-find #"Password length: (\d+)" length-line)))}))

(defn apply-step [n seed]
  (into seed (reverse (subvec seed (dec n) (dec (* 2 n))))))

(defn extend-seed [length initial-seed]
  (reduce (fn [seed step]
            (if (>= (count seed) length)
              (reduced seed)
              (apply-step step seed)))
          initial-seed
          (drop 1 (range))))

(defn get-password [start length seed]
  (subvec seed (dec start) (+ start length -1)))

(defn get-result-1 [input]
  (let [config (parse-input input)
        extended-seed-length (+ (:start config) (:length config) -1)
        extended-seed (extend-seed extended-seed-length (:initial-seed config))]
    (apply str (get-password (:start config) (:length config) extended-seed))))

(def result-1 (get-result-1 input))

(defn decompose [a k]
  (let [n (int (math/ceil (/ (+ -1 (math/sqrt (+ 1 (* 8 (- k a))))) 2)))
        i (int (- (- k a) (* n (dec n) 1/2)))]
    [n i]))

(defn compose [a n i]
  (int (+ a (* n (dec n) 1/2) i)))

(defn get-generator [a k]
  (let [[n i] (decompose a k)]
    (- (* 2 n) i)))

(defn get-first-generator [a k]
  (if (<= k a)
    k
    (recur a (get-generator a k))))

(defn get-password-generators [a start length]
  (map #(get-first-generator a %) (range start (+ start length))))

(defn get-password-with-generators [seed start length]
  (->>
   (get-password-generators (count seed) start length)
   (map #(nth seed (dec %)))))

(defn get-result-2 [input]
  (let [config (parse-input input)
        start (+ (:start config) 100000000000000)]
    (apply str (get-password-with-generators (:initial-seed config) start (:length config)))))

(def result-2 (get-result-2 input))
