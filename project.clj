(defproject coffeetrove "0.1.0"
  :description "Clojure utilities for CoffeeTrove cafe scoring, brew ratios, and origin data"
  :url "https://coffeetrove.com"
  :license {:name "MIT" :url "https://opensource.org/licenses/MIT"}
  :scm {:name "git" :url "https://github.com/arnaudleroy-studio/coffeetrove-clojure"}
  :dependencies [[org.clojure/clojure "1.12.2"]]
  :deploy-repositories [["clojars" {:url "https://repo.clojars.org" :sign-releases false}]]
  :repl-options {:init-ns coffeetrove.core})
