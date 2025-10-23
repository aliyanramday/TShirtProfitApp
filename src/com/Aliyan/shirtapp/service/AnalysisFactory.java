package com.Aliyan.shirtapp.service;

import com.Aliyan.shirtapp.domain.PriceModel;
import com.Aliyan.shirtapp.domain.ProfitCalculator;

/**
 * Factory to build analysis objects from raw parameters.
 */
public class AnalysisFactory {

    /**
     * @param k            starting price
     * @param m            price-sensitivity
     * @param fixedCost    total fixed cost
     * @param variableCost cost per shirt
     * @return a ProfitCalculator wired to these values
     */
    public static ProfitCalculator createProfitCalculator(
            double k, double m, double fixedCost, double variableCost) {
        PriceModel pm = new PriceModel(k, m);
        return new ProfitCalculator(pm, fixedCost, variableCost);
    }
}
