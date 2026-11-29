
(ns experiment19.core
  (:gen-class))

(defn -main
  [& args]

  ;; =====================================
  ;; 1. JAVA STATIC METHODS
  ;; =====================================

  (println "\n--- JAVA STATIC METHODS ---")

  (println "Absolute Value:" (Math/abs -25))

  (println "Maximum Number:" (Math/max 10 20))

  (println "Current Time in Milliseconds:"
           (System/currentTimeMillis))


  ;; =====================================
  ;; 2. CREATE JAVA OBJECTS
  ;; =====================================

  (println "\n--- JAVA OBJECT CREATION ---")

  ;; Create Java ArrayList
  (def java-list (java.util.ArrayList.))

  ;; Create Java HashMap
  (def java-map (java.util.HashMap.))

  (println "Created ArrayList:" java-list)

  (println "Created HashMap:" java-map)


  ;; =====================================
  ;; 3. INVOKE JAVA INSTANCE METHODS
  ;; =====================================

  (println "\n--- JAVA INSTANCE METHODS ---")

  ;; ArrayList methods
  (.add java-list "Clojure")
  (.add java-list "Java")
  (.add java-list "Python")

  (println "ArrayList:" java-list)

  (println "First Element:" (.get java-list 0))

  (println "ArrayList Size:" (.size java-list))


  ;; HashMap methods
  (.put java-map "Name" "Niti")
  (.put java-map "Course" "Clojure")
  (.put java-map "Age" 21)

  (println "HashMap:" java-map)

  (println "Student Name:" (.get java-map "Name"))

  (println "Contains Course Key:"
           (.containsKey java-map "Course"))


  ;; =====================================
  ;; 4. CLOJURE TO JAVA CONVERSION
  ;; =====================================

  (println "\n--- CLOJURE TO JAVA CONVERSION ---")

  ;; Create Clojure vector
  (def clojure-vector [10 20 30 40])

  ;; Convert Clojure vector to Java ArrayList
  (def converted-java-list
    (java.util.ArrayList. clojure-vector))

  (println "Original Clojure Vector:" clojure-vector)

  (println "Converted Java ArrayList:"
           converted-java-list)


  ;; Create Clojure map
  (def clojure-map {:name "Niti" :age 21})

  ;; Convert Clojure map to Java HashMap
  (def converted-java-map
    (java.util.HashMap. clojure-map))

  (println "Original Clojure Map:" clojure-map)

  (println "Converted Java HashMap:"
           converted-java-map)


  ;; =====================================
  ;; 5. JAVA TO CLOJURE CONVERSION
  ;; =====================================

  (println "\n--- JAVA TO CLOJURE CONVERSION ---")

  ;; Convert Java ArrayList to Clojure vector
  (def converted-clojure-vector
    (vec converted-java-list))

  (println "Java ArrayList to Clojure Vector:"
           converted-clojure-vector)


  ;; Convert Java HashMap to Clojure map
  (def converted-clojure-map
    (into {} converted-java-map))

  (println "Java HashMap to Clojure Map:"
           converted-clojure-map)


  (println "\n--- END OF EXPERIMENT 19 ---"))
