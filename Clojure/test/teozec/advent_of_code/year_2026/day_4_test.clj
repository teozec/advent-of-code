(ns teozec.advent-of-code.year-2026.day-4-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-4 :as sut])) ; system under test


(deftest test-result-1
  (let [input-fixture "rgbrgbrgbr\n?rv\no??v???y\n??bg?v??\n??b?????\n???\n"]
    (testing "1"
      (is (= 3 (sut/min-n-instructions "rgbrgbrgbr"))))
    (testing "2"
      (is (= 2 (sut/min-n-instructions "?rv"))))
    (testing "3"
      (is (= 5 (sut/min-n-instructions "o??v???y"))))
    (testing "4"
      (is (= 4 (sut/min-n-instructions "??bg?v??"))))
    (testing "5"
      (is (= 1 (sut/min-n-instructions "??b?????"))))
    (testing "6"
      (is (= 1 (sut/min-n-instructions "???"))))
    (testing "fixture"
      (is (= 16 (sut/get-result-1 input-fixture))))))

(deftest test-result-2
  (let [input-fixture "rro??\n?g\n?g???\n??r?????\n??g?\n??\nyy?v?o\n???v\nb?g??\n?y??v?or\n????r?o\n??\n?????\n?r??v?r\n"]
    (testing "fixture"
      (is (= 16 (sut/get-result-2 input-fixture))))))
