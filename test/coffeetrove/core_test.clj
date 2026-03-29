(ns coffeetrove.core-test
  (:require [clojure.test :refer :all]
            [coffeetrove.core :refer :all]))

(deftest golden-drop-score-test
  (testing "Perfect score with all fields"
    (is (= 65 (golden-drop-score {:has-hours true :has-phone true :has-website true
                                   :has-photos true :has-rating true :has-address true
                                   :independent true}))))
  (testing "Zero score with no fields"
    (is (= 0 (golden-drop-score {}))))
  (testing "Partial score"
    (is (= 20 (golden-drop-score {:has-hours true :has-address true})))))

(deftest brew-ratio-test
  (testing "Pour-over ratio 1:15"
    (let [result (brew-ratio 18 15)]
      (is (= 270.0 (:water-ml result)))
      (is (= "1:15" (:ratio result)))))
  (testing "Espresso ratio 1:2"
    (is (= 36.0 (:water-ml (brew-ratio 18 2))))))

(deftest cafe-url-test
  (testing "Standard cafe URL"
    (is (= "/cafe/paris/cafe-de-flore" (cafe-url "paris" "cafe-de-flore")))))

(deftest origins-by-region-test
  (testing "Africa has at least 2 origins"
    (is (>= (count (get (origins-by-region) "Africa")) 2))))
