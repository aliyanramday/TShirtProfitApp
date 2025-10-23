package com.Aliyan.shirtapp.domain;

import java.util.ArrayList;
import java.util.List;

/**
 * Computes profit P(x) = x*p(x) - (fixedCost + variableCost*x),
 * finds the optimal production level via calculus,
 * and computes break-even points (P(x)=0).
 */
public class ProfitCalculator {

    private final PriceModel priceModel;
    private final double fixedCost;
    private final double variableCost;

    /**
     * @param priceModel    linear price model p(x)=k - m*x
     * @param fixedCost     total fixed cost (£)
     * @param variableCost  cost per unit (£)
     */
    public ProfitCalculator(PriceModel priceModel,
                            double fixedCost,
                            double variableCost) {
        this.priceModel   = priceModel;
        this.fixedCost    = fixedCost;
        this.variableCost = variableCost;
    }

    /**
     * Profit at quantity x:
     *   P(x) = x * p(x) - [fixedCost + variableCost * x]
     */
    public double profitAt(int x) {
        double price    = priceModel.priceAt(x);
        double revenue  = x * price;
        double cost     = fixedCost + (variableCost * x);
        return revenue - cost;
    }

    /**
     * Analytically finds x that maximises P(x). Profit is
     * a quadratic: P(x) = -m x^2 + (k - variableCost)*x - fixedCost.
     * The maximum occurs at x* = (k - variableCost) / (2*m).
     * We round to the nearest integer ≥ 0.
     */
    public int findMaxProfitQuantity() {
        double k = priceModel.getK();
        double m = priceModel.getM();
        double numerator   = k - variableCost;
        double denominator = 2 * m;
        double xOptimal    = numerator / denominator;
        int    result      = (int)Math.round(xOptimal);
        return Math.max(result, 0);
    }

    /**
     * Solves P(x)=0 via the quadratic formula:
     *   a = -m, b = (k - variableCost), c = -fixedCost.
     * Returns any non-negative integer roots (rounded), in ascending order.
     */
    public List<Integer> findBreakEvenQuantities() {
        double k = priceModel.getK();
        double m = priceModel.getM();

        double a = -m;
        double b = (k - variableCost);
        double c = -fixedCost;

        double discriminant = b*b - 4*a*c;
        List<Integer> roots = new ArrayList<>();

        if (discriminant < 0) {
            return roots;  // no real roots
        }

        double sqrtD = Math.sqrt(discriminant);
        double r1 = (-b + sqrtD) / (2*a);
        double r2 = (-b - sqrtD) / (2*a);

        for (double r : new double[]{r1, r2}) {
            int xi = (int)Math.round(r);
            if (xi >= 0) roots.add(xi);
        }

        roots.sort(Integer::compareTo);
        return roots;
    }

    // Getters if needed elsewhere:
    public double getFixedCost()    { return fixedCost; }
    public double getVariableCost() { return variableCost; }
}
