(ns coffeetrove.core
  "Utility functions for CoffeeTrove cafe data and coffee calculations.
   Provides Golden Drop scoring, brew ratio computation, cafe URL building,
   and a registry of coffee origins with flavor profiles."
  (:require [clojure.string :as str]))

(def origins
  "Map of coffee origins with country, region, and tasting notes."
  {:ethiopia   {:country "Ethiopia"   :region "Africa"        :notes ["blueberry" "jasmine" "citrus"]}
   :colombia   {:country "Colombia"   :region "South America" :notes ["caramel" "cherry" "chocolate"]}
   :brazil     {:country "Brazil"     :region "South America" :notes ["nutty" "chocolate" "low-acid"]}
   :kenya      {:country "Kenya"      :region "Africa"        :notes ["blackcurrant" "grapefruit" "wine"]}
   :guatemala  {:country "Guatemala"  :region "Central America" :notes ["cocoa" "toffee" "spice"]}
   :indonesia  {:country "Indonesia"  :region "Asia"          :notes ["earthy" "tobacco" "dark chocolate"]}
   :costa-rica {:country "Costa Rica" :region "Central America" :notes ["honey" "citrus" "bright"]}
   :yemen      {:country "Yemen"      :region "Middle East"   :notes ["dried fruit" "wine" "chocolate"]}})

(def scoring-weights
  "Weights for each data completeness field in Golden Drop score calculation."
  {:has-hours     10
   :has-phone     8
   :has-website   8
   :has-photos    10
   :has-rating    9
   :has-address   10
   :independent   10})

(defn golden-drop-score
  "Calculate a Golden Drop score (0-65) for a cafe based on data completeness.
   Takes a map of boolean flags indicating which data fields are present.
   Independent cafes receive a bonus.

   (golden-drop-score {:has-hours true :has-phone true :has-website false
                       :has-photos true :has-rating true :has-address true
                       :independent true})
   ;; => 57"
  [cafe-data]
  (->> scoring-weights
       (map (fn [[field weight]]
              (if (get cafe-data field false) weight 0)))
       (reduce +)))

(defn brew-ratio
  "Calculate water needed for a given coffee dose and target ratio.
   Standard ratios: 1:15 for pour-over, 1:2 for espresso, 1:17 for drip.
   Returns a map with dose, ratio, and water amounts.

   (brew-ratio 18 15)
   ;; => {:dose-g 18, :ratio \"1:15\", :water-ml 270.0}"
  [dose-grams ratio-water]
  {:dose-g   dose-grams
   :ratio    (str "1:" ratio-water)
   :water-ml (* (double dose-grams) (double ratio-water))})

(defn cafe-url
  "Build a CoffeeTrove cafe detail URL from city and cafe slugs.

   (cafe-url \"paris\" \"cafe-de-flore\")
   ;; => \"/cafe/paris/cafe-de-flore\""
  [city-slug cafe-slug]
  (str "/cafe/" city-slug "/" cafe-slug))

(defn origins-by-region
  "Group coffee origins by their growing region.
   Returns a map of region names to vectors of origin keywords.

   (origins-by-region)
   ;; => {\"Africa\" [:ethiopia :kenya], \"South America\" [:colombia :brazil], ...}"
  []
  (->> origins
       (group-by (fn [[_ v]] (:region v)))
       (map (fn [[region entries]]
              [region (mapv first entries)]))
       (into {})))
