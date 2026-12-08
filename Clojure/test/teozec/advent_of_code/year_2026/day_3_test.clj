(ns teozec.advent-of-code.year-2026.day-3-test
  (:require [clojure.test :refer [deftest is testing]]
            [teozec.advent-of-code.year-2026.day-3 :as sut])) ; system under test


(deftest test-result-1
  (let [input-fixture-1 "#...#\n.....\n.....\n.....\n#...#\n" ; one square
        input-fixture-2 ".#..#\n.....\n.....\n.#..#\n.....\n" ; one square
        input-fixture-3 ".....\n.....\n.##..\n.##..\n.....\n" ; one square
        input-fixture-4 "#.###\n.##.#\n##.##\n.#.#.\n.##.#\n" ; one square
        input-fixture-5 "#..#\n.##.\n.##.\n#..#\n" ; two squares
        input-fixture-6 "#...#\n.....\n..#.#\n.....\n#.#.#\n" ; two squares
        input-fixture-7 "#...#..\n.......\n..#...#\n.......\n#...#..\n.......\n..#...#\n" ; two squares
        input-fixture-8 ".##..\n.##.#\n.....\n#.##.\n..##.\n" ; two squares
        input-fixture-9 "#.#.#\n.....\n#.#.#\n.....\n#.#.#\n" ; five squares
        input-fixture-10 "#####\n#####\n#####\n#####\n#####\n" ; 30 squares
        ]
    (testing "fixture 1"
      (is (= 1 (sut/get-result-1 input-fixture-1))))
    (testing "fixture 2"
      (is (= 1 (sut/get-result-1 input-fixture-2))))
    (testing "fixture 3"
      (is (= 1 (sut/get-result-1 input-fixture-3))))
    (testing "fixture 4"
      (is (= 1 (sut/get-result-1 input-fixture-4))))
    (testing "fixture 5"
      (is (= 2 (sut/get-result-1 input-fixture-5))))
    (testing "fixture 6"
      (is (= 2 (sut/get-result-1 input-fixture-6))))
    (testing "fixture 7"
      (is (= 2 (sut/get-result-1 input-fixture-7))))
    (testing "fixture 8"
      (is (= 2 (sut/get-result-1 input-fixture-8))))
    (testing "fixture 9"
      (is (= 5 (sut/get-result-1 input-fixture-9))))
    (testing "fixture 10"
      (is (= 30 (sut/get-result-1 input-fixture-10))))))

(deftest test-result-2
  (let [input-fixture-1 "#...#\n.....\n.....\n.....\n#...#\n" ; one square
        input-fixture-2 ".#...\n....#\n.....\n#....\n...#.\n" ; one square
        input-fixture-3 "..#..\n.....\n#...#\n.....\n..#..\n" ; one square
        input-fixture-4 "....#..\n.......\n#......\n.......\n......#\n.......\n..#....\n" ; one square
        input-fixture-5 "#..#..#\n.......\n.......\n#..#..#\n.......\n.......\n#..#..#\n" ; six squares
        input-fixture-6 "..#....\n....#..\n.#....#\n...#...\n#....#.\n..#....\n....#..\n" ; six squares
        input-fixture-7 "#.###\n.##.#\n##.##\n.#.#.\n.##.#\n" ; five squares
        input-fixture-8 "#######\n#######\n#######\n#######\n#######\n#######\n#######\n" ; 196 squares
        ]
    (testing "fixture 1"
      (is (= 1 (sut/get-result-2 input-fixture-1))))
    (testing "fixture 2"
      (is (= 1 (sut/get-result-2 input-fixture-2))))
    (testing "fixture 3"
      (is (= 1 (sut/get-result-2 input-fixture-3))))
    (testing "fixture 4"
      (is (= 1 (sut/get-result-2 input-fixture-4))))
    (testing "fixture 5"
      (is (= 6 (sut/get-result-2 input-fixture-5))))
    (testing "fixture 6"
      (is (= 6 (sut/get-result-2 input-fixture-6))))
    (testing "fixture 7"
      (is (= 5 (sut/get-result-2 input-fixture-7))))
    (testing "fixture 8"
      (is (= 196 (sut/get-result-2 input-fixture-8))))))

