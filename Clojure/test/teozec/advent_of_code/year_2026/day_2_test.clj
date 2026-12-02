(ns teozec.advent-of-code.year-2026.day-2-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-2 :as sut])) ; system under test


(deftest test-result-1
  (let [input-fixture-1 [:o :b :b :v :b]
        input-fixture-2 [:r :o :y :g :b :v]
        input-fixture-3 [:v :b :g :y :o :r]
        input-fixture-4 [:v :v :v :v :v :v]]
    (testing "fixture 1"
      (is (= 16 (sut/get-result-1 input-fixture-1))))
    (testing "fixture 2"
      (is (= 11 (sut/get-result-1 input-fixture-2))))
    (testing "fixture 3"
      (is (= 30 (sut/get-result-1 input-fixture-3))))
    (testing "fixture 4"
      (is (= 35 (sut/get-result-1 input-fixture-4))))))

(deftest test-result-2
  (let [input-fixture-1 [:r :y :b :r :y :b]
        input-fixture-2 [:v :r :v :b :v :g]
        input-fixture-3 [:g :r :o :o :v :y :y :o :y :o]
        input-fixture-4 [:r :o :y :g :b :v :r :o :y :g :b :v :r :o :y :g :b :v]]
    (testing "fixture 1"
      (is (= 32 (sut/get-result-2 input-fixture-1))))
    (testing "fixture 2"
      (is (= 33 (sut/get-result-2 input-fixture-2))))
    (testing "fixture 3"
      (is (= 55 (sut/get-result-2 input-fixture-3))))
    (testing "fixture 4"
      (is (= 103 (sut/get-result-2 input-fixture-4))))))
