(ns jorgen.aoc26.dec03
  (:require
    [jorgen.util :as util]))

(def sample1 (util/file->lines "dec03_sample1.txt"))
(def sample2 (util/file->lines "dec03_sample2.txt"))
(def sample3 (util/file->lines "dec03_sample3.txt"))
(def sample4 (util/file->lines "dec03_sample4.txt"))
(def sample5 (util/file->lines "dec03_sample5.txt"))


(defn inbounds? [grid pos n]
  (let [n-max (dec (count grid))
        x (first pos)
        y (second pos)
        x' (+ x n)
        y' (+ y n)]
    (and (<= x' n-max) (<= y' n-max))))

(defn tree? [grid pos]
  (let [val (util/value-in-grid grid pos)]
    (= "#" val)))


(defn tree-square? [grid pos n]
  (let [x (first pos)
        y (second pos)
        x' (+ x n)
        y' (+ y n)
        corners [[x y] [x' y] [x y'] [x' y']]]
    (every? #(tree? grid %) corners)))


(defn tree-squares [grid pos n]
  (let [x (first pos)
        y (second pos)]
    (loop [i n
           j 0
           squares nil]
      (if (zero? i)
        squares
        (let [c1 [x y]
              c2 [(+ x i) (+ y j)]
              c3 [(- (first c2) j) (+ (second c2) i)]
              c4 [(- (first c3) i) (- (second c3) j)]
              corners [c1 c2 c3 c4]]
          (if (and (tree? grid c2) (tree? grid c3) (tree? grid c4))
            (recur (dec i) (inc j) (conj squares corners))
            (recur (dec i) (inc j) squares)))))))


(defn part2 [lines]
  (let [grid (util/parse-grid-of-chars lines)
        grid-size (count grid)
        n-max (dec grid-size)]
    (loop [x 0
           y 0
           n n-max
           squares 0]
      (if (= 0 n)
        squares
        (let [pos [x y]
              tree-squares' (if (tree? grid pos)
                              (tree-squares grid pos n)
                              [])
              no-of-squares (count tree-squares')
              acc (+ squares no-of-squares)]
          (cond
            (= x n-max) (recur 0 (inc y) n acc)
            (= y n-max) (recur 0 0 (dec n) acc)
            :else (recur (inc x) y n acc)))))))


(defn part1 [lines]
  (let [grid (util/parse-grid-of-chars lines)
        n-max (dec (count grid))]
    (loop [x 0
           y 0
           n n-max
           squares 0]
      (if (= 0 n)
        squares
        (let [pos [x y]
              inbounds (inbounds? grid pos n)]
          (if inbounds
            (if (tree-square? grid pos n)
              (recur (inc x) y n (inc squares))
              (recur (inc x) y n squares))
            (if (> (+ x n) n-max)
              (recur 0 (inc y) n squares)
              (recur 0 0 (dec n) squares))))))))


(comment
  (time (part1 (util/file->lines "dec03_sample2.txt")))
  (time (part1 (util/file->lines "dec03_input.txt")))
  (time (part2 (util/file->lines "dec03_sample5.txt")))
  (time (part2 (util/file->lines "dec03_input.txt"))))


