package com.Aliyan.shirtapp.domain;

/**
 * Represents the linear price–demand curve p(x) = k – m * x.
 */
public class PriceModel {
    private final double k;
    private final double m;

    /**
     * @param k starting price (when x = 0)
     * @param m price-sensitivity (price drop per extra shirt)
     */
    public PriceModel(double k, double m) {
        this.k = k;
        this.m = m;
    }

    /**
     * Returns the price per shirt when producing x units.
     */
    public double priceAt(int x) {
        return k - m * x;
    }

    // Getters, if needed elsewhere:
    public double getK() { return k; }
    public double getM() { return m; }
}
