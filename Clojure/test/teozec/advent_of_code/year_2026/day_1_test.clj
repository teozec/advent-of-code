(ns teozec.advent-of-code.year-2026.day-1-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-1 :as sut])) ; system under test

(def input-fixture
  [57 57 55 57 76 78 57 45 43 78 43 76 43 78 57 45 57 76 43 43 76])
  
(deftest test-result-1
  (testing "result 1"
    (is (= 186276 (sut/get-result-1 input-fixture)))))

(deftest test-result-2
  (testing "result 2"
    (is (= 193050 (sut/get-result-2 input-fixture)))))
