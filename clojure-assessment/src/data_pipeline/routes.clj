
(ns data-pipeline.routes
  (:require [data-pipeline.processing :as processing]
            [data-pipeline.database :as database]))

(defn app [request]
  (case (:uri request)

    "/"
    {:status 200
     :headers {"Content-Type" "text/html"}
     :body "<h1>Clojure Data Pipeline</h1>
            <p>Welcome to the Order Management Application.</p>
            <a href='/summary'>View Summary</a><br>
            <a href='/orders'>View Orders</a>"}

    "/summary"
    {:status 200
     :headers {"Content-Type" "application/edn"}
     :body (pr-str (processing/process-orders))}

    "/orders"
    {:status 200
     :headers {"Content-Type" "application/edn"}
     :body (pr-str (database/read-orders))}

    {:status 404
     :headers {"Content-Type" "text/plain"}
     :body "Page Not Found"}))
