
(ns experiment23.core
  (:gen-class))

;; Function that deliberately throws a custom exception
(defn validate-age [age]
  (when (neg? age)
    (throw (ex-info "Age cannot be negative!"
                    {:type :invalid-age
                     :age age})))
  (when (> age 120)
    (throw (ex-info "Age cannot be greater than 120!"
                    {:type :invalid-age
                     :age age})))
  (println "Valid Age:" age))

(defn -main [& args]

  (println "\n--- EXCEPTION HANDLING IN CLOJURE ---")

  ;; 1. ArithmeticException
  (println "\n--- ARITHMETIC EXCEPTION ---")
  (try
    (println "Performing Division...")
    (println "Result:" (quot 10 0))
    (catch ArithmeticException e
      (println "Exception Caught:" (.getMessage e))
      (println "Recovery: Division by zero is not allowed."))
    (finally
      (println "Finally: Arithmetic block completed.")))

  ;; 2. NullPointerException
  (println "\n--- NULL POINTER EXCEPTION ---")
  (try
    (let [text nil]
      (println "String Length:" (.length ^String text)))
    (catch NullPointerException e
      (println "Exception Caught: Null value detected.")
      (println "Recovery: Please provide a valid string."))
    (finally
      (println "Finally: Null pointer block completed.")))

  ;; 3. Custom Exception
  (println "\n--- CUSTOM EXCEPTION ---")
  (try
    (println "Checking Age...")
    (validate-age -5)
    (catch clojure.lang.ExceptionInfo e
      (println "Exception Message:" (ex-message e))
      (println "Exception Data:" (ex-data e))
      (println "Error Type:" (:type (ex-data e)))
      (println "Invalid Age:" (:age (ex-data e)))
      (println "Recovery: Please enter a valid age."))
    (finally
      (println "Finally: Custom exception block completed.")))

  ;; Successful validation
  (println "\n--- SUCCESSFUL EXECUTION ---")
  (try
    (validate-age 21)
    (catch clojure.lang.ExceptionInfo e
      (println "Error:" (ex-message e)))
    (finally
      (println "Finally: Validation completed.")))

  )
