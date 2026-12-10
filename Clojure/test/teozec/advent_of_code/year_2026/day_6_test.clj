(ns teozec.advent-of-code.year-2026.day-6-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-6 :as sut])) ; system under test


(deftest test-result-1
  (let [input-fixture "7-8\n6-9,8\n1-4,6\n5-7,6,2\n9-2,4\n3-1\n8-3\n"]
    (testing "fixture"
      (is (= 6 (sut/get-result-1 input-fixture))))))


(deftest test-result-2
  (let [input-fixture "7-8\n6-9,8\n1-4,6\n5-7,6,2\n9-2,4\n3-1\n8-3\n"]
    (testing "fixture"
      (is (= "12,22" (sut/get-result-2 input-fixture [11 20] [10 22] [12 20] 7))))))
