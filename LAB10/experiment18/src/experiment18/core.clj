
(ns experiment18.core
  (:gen-class))

(defn -main
  [& args]

 

  (println "\n--- MAP OPERATIONS ---")

  ;; First collection: Vector
  (def numbers [1 2 3 4 5 6 7 8 9 10])

  (println "Original Vector:" numbers)

  ;; Square each element
  (println "Squares:" (map #(* % %) numbers))


  ;; Second collection: List
  (def numbers-list (list 2 4 6 8 10))

  (println "Original List:" numbers-list)

  ;; Square each element
  (println "Squares of List:"
           (map #(* % %) numbers-list))



  (println "\n--- FILTER OPERATIONS ---")

  (println "Even numbers from Vector:"
           (filter even? numbers))

  
  (println "Numbers greater than 5 from List:"
           (filter #(> % 5) numbers-list))



  (println "\n--- REDUCE OPERATIONS ---")

  (println "Sum of Vector:"
           (reduce + numbers))

  (println "Sum of List:"
           (reduce + numbers-list))



  (println "\n--- TAKE AND DROP OPERATIONS ---")

 
  (println "Take first 3 from Vector:"
           (take 3 numbers))


  (println "Drop first 2 from Vector:"
           (drop 2 numbers))

  
  (println "Take first 2 from List:"
           (take 2 numbers-list))

 
  (println "Drop first 2 from List:"
           (drop 2 numbers-list))


  

  (println "\n--- THREADING MACRO OPERATIONS ---")

  
  (println "Vector Pipeline:"
           (->> numbers
                (map #(* % %))
                (filter even?)
                (take 3)))

  
  (println "List Pipeline:"
           (->> numbers-list
                (map #(* % %))
                (filter even?)
                (take 3)))


  (println "\n--- END OF EXPERIMENT 18 ---"))
