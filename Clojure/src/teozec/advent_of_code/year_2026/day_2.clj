(ns teozec.advent-of-code.year-2026.day-2)

(def filename "inputs/year_2026/day_2.txt")

(def input
  (->> filename
       (slurp)
       (remove Character/isWhitespace)
       (map (comp keyword str))))

(def pattern (cycle [:r :o :y :g :b :v]))

(defn steps [from to]
  (->> pattern
       (drop-while (partial not= from))
       (map-indexed vector)
       (rest)
       (filter (fn [[_ value]] (= value to)))
       (first)
       (first)))

(defn path-length [path]
  (:length
   (reduce
    (fn [{:keys [length from]} to]
     {:length (+ length (steps from to))
      :from to})
    {:length 0 :from (first pattern)}
    path)))

(defn rearrange [path]
  (sort
   (fn [x y] (> (steps (first pattern) x)
                (steps (first pattern) y)))
   path))


(defn get-result-1 [input]
  (path-length input))

(defn get-result-2 [input]
  (path-length (rearrange input)))

(def result-1 (get-result-1 input))
(def result-2 (get-result-2 input))
