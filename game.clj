(def low (atom nil))
(def high (atom nil))
(def current-guess (atom nil))

(defn start [n m]
  (reset! low n)
  (reset! high m)
  (reset! current-guess nil)
  "Я готов...")

(defn guess-my-number []
  (if (nil? @current-guess)
    (reset! current-guess (int (/ (+ @low @high) 2)))
    @current-guess))

(defn smaller []
  (reset! high (dec @current-guess))
  (reset! current-guess (int (/ (+ @low @high) 2))))

(defn bigger []
  (reset! low (inc @current-guess))
  (reset! current-guess (int (/ (+ @low @high) 2))))