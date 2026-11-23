(ns data-pipeline.processing)

(def orders
  [{:id 1 :customer "Aman" :amount 500 :category "Electronics"}
   {:id 2 :customer "Riya" :amount 200 :category "Clothing"}
   {:id 3 :customer "Rahul" :amount 50 :category "Food"}
   {:id 4 :customer "Priya" :amount 800 :category "Electronics"}
   {:id 5 :customer "Karan" :amount 150 :category "Clothing"}])

(defn process-orders []
  (let [mapped-orders
        (map #(update % :amount * 1.10) orders)

        filtered-orders
        (filter #(>= (:amount %) 100) mapped-orders)

        total-amount
        (reduce + (map :amount filtered-orders))]

    {:orders (vec filtered-orders)
     :total total-amount
     :count (count filtered-orders)}))