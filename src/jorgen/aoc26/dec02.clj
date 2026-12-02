(ns jorgen.aoc26.dec02
  (:require
    [jorgen.util :as util]))


(def colors (map str "roygbv"))
(def no-colors (count colors))


(defn part1 [program]
  (loop [acc 0
         color-window colors
         program program]
    (if (empty? program)
      acc
      (let [c (first program)
            idx (util/find-first-index #(= c %) color-window)]
        (cond
          (= idx 0)
            (recur (+ acc no-colors) (concat color-window colors) (rest program))
          (nil? idx)
            (recur acc (concat color-window colors) program)
          :else
            (recur (+ acc idx) (drop idx color-window) (rest program)))))))


(defn part2 [program]
  (let [ifreqs (frequencies program)]
    (part1
      (reduce (fn [acc c]
                (let [frequency-of-char (or (get ifreqs c) 0)]
                  (concat acc
                          (repeat frequency-of-char c))))
              ()
              ["r" "v" "b" "g" "y" "o"]))))


(comment
  (time (part1 (util/line->array "dec02_input.txt")))
  (time (part2 (util/line->array "dec02_input.txt"))))

