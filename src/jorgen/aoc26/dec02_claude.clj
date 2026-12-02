(ns jorgen.aoc26.dec02-claude
  (:require
    [clojure.string :as str]))

; How it differs from your version:
;
; - Arithmetic instead of a growing window. Each colour becomes a
;   position 0–5 via (zipmap "roygbv" (range)). The distance from one
;   waypoint to the next is then (inc (mod (- to from 1) 6)). The inc
;   and the - 1 make the same colour come out as 6 instead of 0. This
;   replaces find-first-index, the concat-ed colour window and the
;   three-way cond.

; - reduce instead of loop/recur for part 1. The state is a small map
;   {:pos :total} updated with ->, update and assoc.

; - Part 2 actually runs the greedy rule. Your hardcoded order r v b g y
;   o works because always taking the longest move happens to give that
;   order. greedy-order follows the rule as the puzzle states it
;   instead. It keeps the remaining counts from frequencies and at each
;   step picks the best colour with max-key. It removes a colour from
;   the map with dissoc when it's used up, so no (or ... 0) is needed.

; - The input is a plain string. parse trims it and maps each character
;   to its position, so the functions take "obbvb" directly and no
;   line->array helper is needed.


(def color->pos (zipmap "roygbv" (range)))
(def n-colors (count color->pos))

(zipmap "roygbv" (range))

(defn distance
  "Steps from waypoint position `from` to the next waypoint of position `to`.
   Same colour means a full lap, so the result is 1..n-colors, never 0."
  [from to]
  (inc (mod (- to from 1) n-colors)))


(defn parse [s]
  (map color->pos (str/trim s)))


(defn travel
  "Total distance for following the positions in order, starting at red."
  [targets]
  (:total (reduce (fn [{:keys [pos] :as state} target]
                    (-> state
                        (update :total + (distance pos target))
                        (assoc :pos target)))
                  {:pos 0 :total 0}
                  targets)))


(defn part1 [input]
  (travel (parse input)))


(defn greedy-order
  "Reorders the targets so that each step takes the longest available move."
  [targets]
  (loop [pos 0
         remaining (frequencies targets)
         order []]
    (if (empty? remaining)
      order
      (let [best (apply max-key #(distance pos %) (keys remaining))]
        (recur best
               (if (= 1 (remaining best))
                 (dissoc remaining best)
                 (update remaining best dec))
               (conj order best))))))


(defn part2 [input]
  (travel (greedy-order (parse input))))


(comment
  (part1 "obbvb")                                           ;; 16
  (part2 "rybryb")                                          ;; 32
  (time (part1 (slurp "resources/dec02_input.txt")))
  (time (part2 (slurp "resources/dec02_input.txt"))))
