(ns jorgen.aoc26.dec02-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc26.dec02 :refer :all]))


(deftest testing-robot-steps
  (testing "It should count robot steps"
    (is (= 3577 (part1 (util/line->array "dec02_input.txt"))))
    (is (= 5947 (part2 (util/line->array "dec02_input.txt"))))))
