(ns teozec.advent-of-code.year-2026.day-8-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-8 :as sut])) ; system under test


(deftest test-result-1
  (let [input-fixture "Seed: abcde\nPassword start: 60\nPassword length: 8\n"]
    (testing "fixture"
      (is (= "dceacbed" (sut/get-result-1 input-fixture))))))

(deftest test-result-2
  (let [input-fixture "Seed: abcde\nPassword start: 60\nPassword length: 8\n"]
    (testing "fixture"
      (is (= "edebcaac" (sut/get-result-2 input-fixture))))))
