(ns jorgen.aoc26.dec01
  (:require
    [clojure.string :as str]
    [jorgen.util :as util]))


(defn id-multiplier [lines take-fn]
  (->> lines
       frequencies
       (sort-by val)
       (take-fn 3)
       keys
       (map parse-long)
       (reduce *)))

(defn part1 [lines]
  (id-multiplier lines take-last))


(defn part2 [lines]
  (id-multiplier lines take))


(comment
  (time (part1 (util/file->lines "dec01_sample.txt")))
  (time (part1 (util/file->lines "dec01_input.txt")))
  (time (part2 (util/file->lines "dec01_sample.txt")))
  (time (part2 (util/file->lines "dec01_input.txt"))))


