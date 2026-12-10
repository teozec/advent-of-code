(ns teozec.advent-of-code.year-2026.day-6
  (:require [clojure.string :as string]
            [clojure.set :as set]
            [clojure.core.matrix :as matrix]
            [clojure.math :as math]))
(matrix/set-current-implementation :vectorz)

(def filename "inputs/year_2026/day_6.txt")

(def input (slurp filename))

(defn parse-line [line]
  (let [matches (rest (re-find #"(\d+)-(\d+)(?:,(\d+))?(?:,(\d+))?(?:,(\d+))?" line))
        start (parse-long (first matches))
        connections (into #{} (map parse-long (filter some? (rest matches))))]
    (cons [start connections]
          (map #(vector % #{start}) connections))))

(defn merge-connections [old new]
  (into new old))

(defn insert-connections [connection-map connected connections]
  (update connection-map connected merge-connections connections))

(defn insert-all-connections [connection-map connection-list]
  (reduce #(insert-connections %1 (first %2) (second %2)) connection-map connection-list))

(defn parse-lines [lines]
  (->> lines
       (reduce #(insert-all-connections %1 (parse-line %2)) {})))

(defn vertex? [node connection-map]
  (= (count (get connection-map node)) 2))

(defn internal-node? [node connection-map]
  (= (count (get connection-map node)) 4))

(defn get-vertices [connection-map]
  (filter #(vertex? % connection-map) (keys connection-map)))

(defn get-side-from [from next connection-map]
  (if (vertex? next connection-map)
    [from next]
    (into
     [from]
     (get-side-from next
                    (first (filter #(and (not (internal-node? % connection-map))
                                         (not (= from %)))
                                   (get connection-map next)))
                    connection-map))))

(defn get-row-below [above-row from connection-map]
  (reduce
   (fn [row above]
     (into row (set/intersection (into #{} (filter #(not (some #{%} above-row)) (get connection-map above)))
                                 (get connection-map (last row)))))
   [from]
   (rest above-row)))

(defn get-grid [connection-map]
  (let [top-vertex (first (get-vertices connection-map))
        top-side (get-side-from top-vertex (first (get connection-map top-vertex)) connection-map)
        left-side (get-side-from top-vertex (second (get connection-map top-vertex)) connection-map)]
    (reduce
     (fn [rows row-first]
       (conj rows
             (get-row-below (last rows) row-first connection-map)))
     [top-side]
     (rest left-side))))

(defn midpoint [grid]
  (let [mid-row (nth grid (/ (count grid) 2))]
    (nth mid-row (/ (count mid-row) 2))))

(defn get-result-1 [input]
  (->> input
       (string/split-lines)
       (parse-lines)
       (get-grid)
       (midpoint)))

(def result-1 (get-result-1 input))

(defn find-coordinates [id-to-find grid]
  (first
   (keep-indexed
    (fn [row-index row]
      (let [coords-or-empty
            (keep-indexed (fn [col-index id] (when (= id id-to-find) [row-index col-index]))
                          row)]
        (when (seq coords-or-empty) (first coords-or-empty))))
    grid)))

(defn cartesian->homogeneous [coord]
  (conj coord 1))

(defn homogeneous->cartesian [coord]
  (take 2 coord))

(defn find-homogeneous-coordinates [id-to-find grid]
  (cartesian->homogeneous (find-coordinates id-to-find grid)))

(defn vecs->matrix [vec-a vec-b vec-c]
  (matrix/transpose [vec-a vec-b vec-c]))

(defn homogeneous-matrix-at-coordinates [a b c grid]
  (vecs->matrix (find-homogeneous-coordinates a grid)
                (find-homogeneous-coordinates b grid)
                (find-homogeneous-coordinates c grid)))

(defn get-transformation [from to]
  (matrix/mmul to (matrix/inverse from)))

(defn get-result-2 [input dest-1 dest-2 dest-3 id]
  (let [grid (->> input (string/split-lines) (parse-lines) (get-grid))
        from (homogeneous-matrix-at-coordinates 1 2 3 grid)
        to (vecs->matrix (cartesian->homogeneous dest-1)
                         (cartesian->homogeneous dest-2)
                         (cartesian->homogeneous dest-3))
        transform (get-transformation from to)]
    (apply format
           "%d,%d"
           (->> grid
                (find-homogeneous-coordinates id)
                (matrix/mmul transform)
                (homogeneous->cartesian)
                (map math/round)))))

(def result-2 (get-result-2 input [47 30] [29 59] [56 35] 2026))
