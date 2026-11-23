
(ns data-pipeline.core
  (:require [ring.adapter.jetty :as jetty]
            [data-pipeline.processing :as processing]
            [data-pipeline.database :as database]
            [data-pipeline.routes :as routes]))

(defn -main []
  (println "\n========== CLOJURE DATA PIPELINE ==========")

  (println "\n1. Processing Dataset...")
  (let [processed-data (processing/process-orders)]
    (println "Processed Summary:")
    (println (pr-str processed-data))

    (println "\n2. Creating Database...")
    (database/create-table)

    (println "\n3. Saving Processed Orders...")
    (database/save-orders (:orders processed-data))

    (println "\n4. Reading Orders From Database...")
    (let [records (database/read-orders)]
      (println (pr-str records)))

    (println "\n5. Total Orders:" (:count processed-data))
    (println "6. Total Amount:" (:total processed-data)))

  (println "\n7. Starting Ring HTTP Server...")
  (println "Application running on port 3000")

  (jetty/run-jetty routes/app {:port 3000 :join? true}))
