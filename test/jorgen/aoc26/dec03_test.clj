(ns jorgen.aoc26.dec03-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc26.dec03 :refer :all]))


(deftest testing-
  (testing "It should "
    (is (= 1 (part1 (util/file->lines "dec03_sample1.txt"))))
    (is (= 1 (part1 (util/file->lines "dec03_input.txt"))))))


  ;(testing "It should "
  ;  (is (= 1 (part2 (util/file->lines "dec03_sample1.txt"))))
  ;  (is (= 1 (part2 (util/file->lines "dec03_input.txt"))))))
