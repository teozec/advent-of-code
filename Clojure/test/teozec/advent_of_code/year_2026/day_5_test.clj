(ns teozec.advent-of-code.year-2026.day-5-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-5 :as sut])) ; system under test


(deftest test-result-1
  (let [input-fixture "[9] [*9] [/2] [1->9] [oct] [bksp]\n"]
    (testing "fixture"
      (is (= 4268 (sut/get-result-1 input-fixture))))))

(deftest test-result-2
  (let [input-fixture "[9] [*9] [/2] [1->9] [oct] [bksp]\n"]
    (testing "fixture"
      (is (= 35332647 (sut/get-result-2 input-fixture))))))
