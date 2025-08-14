(ns http-test.core
  (:require [org.httpkit.server :refer [run-server]])
  (:gen-class))

(defn app [req]
  {:status 200 
   :headers {"Content-Type" "text/html"}
   :body (str "Hello, World!")})

(defn -main [& args]
  (run-server app {:port 3000})
  (println "Inicializando na porta 3000"))
