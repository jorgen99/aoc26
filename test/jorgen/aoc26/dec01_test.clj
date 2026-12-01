(ns jorgen.aoc26.dec01-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc26.dec01 :refer :all]))


(deftest testing-multiplying-ids
  (testing "It should multiply the three most common ids"
    (is (= 186276 (part1 (util/file->lines "dec01_sample.txt"))))
    (is (= 294403265 (part1 (util/file->lines "dec01_input.txt")))))


  (testing "It should multiply the three least common ids"
    (is (= 193050 (part2 (util/file->lines "dec01_sample.txt"))))
    (is (= 27766011 (part2 (util/file->lines "dec01_input.txt"))))))
