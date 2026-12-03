(ns jorgen.util
  (:require [clojure.string :as str]))

(def nesw [:n :e :s :w])
(def eswn [:e :s :w :n])
(def clockwise (zipmap nesw eswn))
(def all-directions [:e :se :s :sw :w :nw :n :ne])


(defn file->lines [filename]
  (->> filename
       (str "resources/")
       slurp
       str/split-lines))


(defn line->array [filename]
  (->> filename
       (str "resources/")
       slurp
       str/trim-newline
       (map str)))


(defn char->int [^Character c]
  (Character/digit c 10))


(defn find-first
  "The first element where the predicate is true"
  [f col]
  (first (filter f col)))


#_(defn find-first
    "Index of the first element where the predicate is true"
    [f col]
    (reduce
      (fn [_ x]
        (when (f x) (reduced x)))
      nil
      col))

(defn find-first-index
  "Index of the first element where the predicate is true"
  [f col]
  (first
    (keep-indexed
      (fn [idx x]
        (when (f x) idx))
      col)))



(defn digit? [c]
  (nat-int? (char->int c)))



(defn first-digit [col]
  (find-first digit? col))


(defn first-and-last [col]
  ((juxt first last) col))


(defn parse-number-str [line]
  (re-seq #"-?\d+" line))


(defn parse-longs [line]
  (->> (parse-number-str line)
       (mapv parse-long)))


(defn gcd
  "Calculate the greatest common divisor with the Euclidean algoritm.
   https://en.wikipedia.org/wiki/Greatest_common_divisor#Euclidean_algorithm
  "
  [a b]
  (if (zero? b)
    a
    (recur b (mod a b))))


(defn lcm
  "Calculate the least common multiple using the greatest common divisor.
   https://en.wikipedia.org/wiki/Least_common_multiple#Using_the_greatest_common_divisor
  "
  [a b]
  (* (abs a) (/ (abs b) (gcd a b))))


(defn lcm-multiple
  "The least common multiple for more than two numbers."
  [numbers]
  (reduce lcm (first numbers) (rest numbers)))


(defn parse-grid-of-chars [lines]
  (mapv #(mapv str %) lines))


(defn value-in-grid [grid pos]
  (get-in grid (reverse pos)))


(defn set-value-in-grid [grid pos value]
  (assoc-in grid (reverse pos) value))


(defn update-value-in-grid [grid pos update-fn]
  (update-in grid (reverse pos) update-fn))


(defn inc-value-in-grid
  "If initial value on pos is not a number set it to 1,
   otherwise increment it
       ....
       .1..
       ....

   (inc-value-in-grid grid [3 0])
    =>
       ...1
       .1..
       ....
   "
  [grid pos]
  (update-in grid (reverse pos) #(if (number? %) (inc %) 1)))


(defn take-step
  "Given a direction and a position get the new position.
   Ignoring 'going out of the grid' resulting in -1
  Ex.
        [1 2] :n  => [1 1]
        [3 8] :e  => [4 8]
        [3 8] :sw => [2 9]
        [1 0] :n  => [1 -1]
  "
  [[x y] direction]
  (case direction
    :n [x (dec y)]
    :e [(inc x) y]
    :s [x (inc y)]
    :w [(dec x) y]
    :ne [(inc x) (dec y)]
    :se [(inc x) (inc y)]
    :sw [(dec x) (inc y)]
    :nw [(dec x) (dec y)]))


(defn neighbor-positions [pos grid dirs]
  (->> dirs
       (map #(take-step pos %))
       (remove (fn [[x _]] (< x 0)))
       (remove (fn [[_ y]] (< y 0)))
       (remove (fn [[x _]] (>= x (count (first grid)))))
       (remove (fn [[_ y]] (>= y (count grid))))))


(defn indicies-of-char
  "Find the indicies of the supplied char/string
  Ex.
      [\\*, '.234.*.#.321*.']  => (5, 12)
      ['#', ['.' '.' '#' '.' '#' '.'] => (2, 4)
  "
  [char col]
  (reduce (fn [acc [i s]]
            (if (= s char)
              (conj acc i)
              acc))
          []
          (map-indexed vector col)))


(defn positions-of-char-in-grid [char grid]
  (->> grid
       (map-indexed vector)
       (mapcat (fn [[i line]]
                 (map (fn [j] [i j]) (indicies-of-char char line))))
       (remove empty?)
       (map reverse)))


(defn transpose [grid]
  (apply mapv vector grid))




(defn print-grid
  "Prints a grid of characters. If :idxs is supplied as
   the first arg, then it will print line and column
   indexes around the grid

   (print-grid :idxs grid)
   =>
        012345
     0  ......
     1  ..##..
     2  ..##..
     3  ......
   "
  ([grid]
   (print-grid nil grid))
  ([idxs? grid]
   (let [height (count grid)
         hw (count (str height))
         width (count (first grid))
         tens (int (/ width 10))
         singles (mod width 10)
         top (str/join (conj (vec (repeat tens (str/join (range 10))))
                             (str/join (range singles))))]
     (if (= :idxs idxs?)
       (printf (str "%" hw "s  %s\n") (str/join (repeat hw " ")) top)
       nil)
     (doseq [i (range height)]
       (let [line (str/join (grid i))]
         (if (= :idxs idxs?)
           (printf (str "%" hw "s  %s\n") i line)
           (prn line)))))))


(defn parse-blocks [lines]
  (loop [blocks []
         remaining lines]
    (if (empty? remaining)
      blocks
      (recur (conj blocks (take-while not-empty remaining))
             (rest (drop-while not-empty remaining))))))


(defn grid-of-longs [lines]
  (->> lines
       (map #(str/split % #"\W"))
       (map #(map parse-long %))))


(defn zip [xs ys]
  (map vector xs ys))


(defn coordinates [grid]
  (for [y (range 0 (count grid))
        x (range 0 (count (first grid)))]
    [x y]))


(defn swap [i j col]
  (let [vi (nth col i)
        vj (nth col j)]
    (assoc col i vj j vi)))


(defn halves [s]
  (let [mid (quot (count s) 2)]
    [(subs s 0 mid) (subs s mid)]))


(defn index-of [i col]
  (first
    (keep-indexed #(when (= %2 i) %1) col)))


(defn number-from-number-col [col]
  (parse-long (apply str col)))
