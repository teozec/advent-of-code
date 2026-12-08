(ns teozec.advent-of-code.year-2026.day-7-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-7 :as sut])) ; system under test


(deftest test-result-1
  (let [input-fixture "A is at 10606,13707\nB is +17,-161 from A\nC is -91,+60 from D\nE is at 10379,13888\nG is +0,-0 from H\nSHOVEL is between F and C\nF is at 9960,13817\nD is between E and B\n"]
    (testing "fixture"
      (is (= "10185,13797" (sut/get-result-1 input-fixture))))))
