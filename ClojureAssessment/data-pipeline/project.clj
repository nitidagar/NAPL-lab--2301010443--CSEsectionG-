(defproject data-pipeline "0.1.0-SNAPSHOT"
  :description "Clojure Data Pipeline"
  :dependencies [[org.clojure/clojure "1.12.0"]
                 [ring/ring-core "1.12.2"]
                 [ring/ring-jetty-adapter "1.12.2"]
                 [org.clojure/java.jdbc "0.7.12"]
                 [org.xerial/sqlite-jdbc "3.46.1.0"]]
  :main data-pipeline.core)