
(ns experiment17.core
  (:gen-class))

(defn -main
  [& args]

  ;; =================================
  ;; 1. LIST OPERATIONS
  ;; =================================

  (println "\n--- LIST OPERATIONS ---")

  ;; Create a list
  (def original-list (list 10 20 30 40))

  ;; Display original list
  (println "Original List:" original-list)

  ;; first operation
  (println "First Element:" (first original-list))

  ;; rest operation
  (println "Rest of List:" (rest original-list))

  ;; conj operation
  (def new-list (conj original-list 5))

  (println "New List after conj:" new-list)

  ;; Demonstrate immutability
  (println "Original List remains:" original-list)


  ;; =================================
  ;; 2. VECTOR OPERATIONS
  ;; =================================

  (println "\n--- VECTOR OPERATIONS ---")

  ;; Create a vector
  (def original-vector [10 20 30 40])

  (println "Original Vector:" original-vector)

  ;; conj operation
  (def new-vector (conj original-vector 50))

  (println "New Vector after conj:" new-vector)

  ;; get operation
  (println "Element at index 2:" (get original-vector 2))

  ;; count operation
  (println "Total elements:" (count original-vector))

  ;; Demonstrate immutability
  (println "Original Vector remains:" original-vector)


  ;; =================================
  ;; 3. MAP OPERATIONS
  ;; =================================

  (println "\n--- MAP OPERATIONS ---")

  ;; Create a map
  (def original-map
    {:name "Niti"
     :age 20
     :city "Delhi"})

  (println "Original Map:" original-map)

  ;; assoc operation - update age
  (def updated-map (assoc original-map :age 21))

  (println "Map after assoc:" updated-map)

  ;; dissoc operation - remove city
  (def new-map (dissoc updated-map :city))

  (println "Map after dissoc:" new-map)

  ;; get operation
  (println "Student Name:" (get original-map :name))

  ;; Demonstrate immutability
  (println "Original Map remains:" original-map)


  ;; =================================
  ;; 4. SET OPERATIONS
  ;; =================================

  (println "\n--- SET OPERATIONS ---")

  ;; Create a set
  (def original-set #{10 20 30 40})

  (println "Original Set:" original-set)

  ;; conj operation - add element
  (def updated-set (conj original-set 50))

  (println "Set after conj:" updated-set)

  ;; disj operation - remove element
  (def new-set (disj updated-set 20))

  (println "Set after disj:" new-set)

  ;; contains? operation
  (println "Contains 30?" (contains? new-set 30))

  ;; Demonstrate immutability
  (println "Original Set remains:" original-set)


  (println "\n--- END OF EXPERIMENT 17 ---"))
