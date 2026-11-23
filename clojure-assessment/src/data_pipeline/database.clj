
(ns data-pipeline.database
  (:import [java.sql DriverManager SQLException]))

(def database-url "jdbc:sqlite:orders.db")

(defn create-table []
  (try
    (with-open [connection (DriverManager/getConnection database-url)
                statement (.createStatement connection)]
      (.execute statement
                "CREATE TABLE IF NOT EXISTS orders
         (id INTEGER PRIMARY KEY,
          customer TEXT,
          amount REAL,
          category TEXT)"))
    (println "Database table created successfully.")
    (catch SQLException e
      (println "Database creation error:" (.getMessage e)))))

(defn save-orders [orders]
  (try
    (with-open [connection (DriverManager/getConnection database-url)]
      (with-open [statement (.createStatement connection)]
        (.executeUpdate statement "DELETE FROM orders"))

      (with-open [statement
                  (.prepareStatement connection
                                     "INSERT INTO orders (id, customer, amount, category)
                     VALUES (?, ?, ?, ?)")]
        (doseq [order orders]
          (.setInt statement 1 (:id order))
          (.setString statement 2 (:customer order))
          (.setDouble statement 3 (double (:amount order)))
          (.setString statement 4 (:category order))
          (.executeUpdate statement)))
      (println "Orders saved successfully.")
      true)
    (catch SQLException e
      (println "Database write error:" (.getMessage e))
      false)))

(defn read-orders []
  (try
    (with-open [connection (DriverManager/getConnection database-url)
                statement (.createStatement connection)
                result-set (.executeQuery statement "SELECT * FROM orders")]
      (loop [orders []]
        (if (.next result-set)
          (recur
           (conj orders
                 {:id (.getInt result-set "id")
                  :customer (.getString result-set "customer")
                  :amount (.getDouble result-set "amount")
                  :category (.getString result-set "category")}))
          orders)))
    (catch SQLException e
      (println "Database read error:" (.getMessage e))
      [])))
