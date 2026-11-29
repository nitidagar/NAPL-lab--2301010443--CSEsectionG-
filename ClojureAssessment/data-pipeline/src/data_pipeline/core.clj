
(ns data-pipeline.core
  (:require [clojure.java.jdbc :as jdbc]
            [ring.adapter.jetty :as jetty]
            [ring.util.response :as response])
  (:gen-class))

(def db
  {:classname "org.sqlite.JDBC"
   :subprotocol "sqlite"
   :subname "employees.db"})

(def employees
  [{:name "Niti" :dept "IT" :salary 50000}
   {:name "Kabir" :dept "HR" :salary 30000}
   {:name "Kavya" :dept "IT" :salary 60000}
   {:name "Ayush" :dept "Finance" :salary 40000}])

(defn process-data []
  (let [data (filter #(> (:salary %) 35000) employees)
        data (map #(assoc % :bonus (* 0.10 (:salary %))) data)
        total (reduce + (map :salary data))]
    {:employees data
     :total-salary total}))

(defn create-table []
  (jdbc/execute! db
                 ["CREATE TABLE IF NOT EXISTS employees
      (id INTEGER PRIMARY KEY AUTOINCREMENT,
       name TEXT,
       dept TEXT,
       salary INTEGER)"]))

(defn save-data []
  (try
    (jdbc/execute! db ["DELETE FROM employees"])
    (doseq [emp (:employees (process-data))]
      (jdbc/insert! db :employees
                    (select-keys emp [:name :dept :salary])))
    (println "Data saved successfully.")
    (catch Exception e
      (println "Database error:" (.getMessage e)))))

(defn read-data []
  (try
    (jdbc/query db ["SELECT * FROM employees"])
    (catch Exception e
      (println "Database error:" (.getMessage e))
      [])))

(defn handler [request]
  (cond
    (= "/" (:uri request))
    (response/response "Welcome to Niti's World of Data Pipeline!")

    (= "/employees" (:uri request))
    (response/response
     (pr-str (:employees (process-data))))

    (= "/summary" (:uri request))
    (response/response
     (pr-str (process-data)))

    (= "/database" (:uri request))
    (response/response
     (pr-str (read-data)))

    :else
    (response/not-found "Page not found")))

(defn -main [& args]
  (try
    (create-table)
    (save-data)

    (println "\nProcessed Employee Data:")
    (println (pr-str (:employees (process-data))))

    (println "\nTotal Salary:")
    (println (:total-salary (process-data)))

    (println "\nDatabase Data:")
    (println (pr-str (read-data)))

    (println "\nServer running at http://localhost:3000")
    (jetty/run-jetty handler {:port 3000 :join? true})

    (catch Exception e
      (println "Error:" (.getMessage e)))))