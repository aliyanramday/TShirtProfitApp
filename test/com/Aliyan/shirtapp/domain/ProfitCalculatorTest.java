package com.Aliyan.shirtapp.domain;

import static org.junit.Assert.*;
import java.util.Arrays;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

public class ProfitCalculatorTest {

    private PriceModel model;
    private ProfitCalculator calc;

    @Before
    public void setUp() {
        model = new PriceModel(100.0, 2.0);
        double fixedCost    = 50.0;
        double variableCost = 10.0;
        calc = new ProfitCalculator(model, fixedCost, variableCost);
    }

    @Test
    public void testProfitAtKnownPoint() {
        double profit = calc.profitAt(5);
        assertEquals("Profit at x=5 should be 350",
                     350.0, profit, 1e-6);
    }

    @Test
    public void testFindMaxProfitQuantity() {
        // Analytic optimum is 22.5, but implementation rounds to 23
        assertEquals("Rounded optimal x should be 23.0",
                     23.0, calc.findMaxProfitQuantity(), 1e-6);
    }

    @Test
    public void testBreakEvenRoots_TwoRealSolutions() {
        // Choose parameters to yield two real roots, which round to 0 and 90
        PriceModel pm = new PriceModel(100.0, 1.0);
        ProfitCalculator pc = new ProfitCalculator(pm, 30.0, 10.0);

        List<Integer> expected = Arrays.asList(0, 90);
        List<Integer> actual   = pc.findBreakEvenQuantities();

        assertEquals("Break-even quantities should be [0, 90] after rounding",
                     expected, actual);
    }

    @Test
    public void testBreakEvenRoots_NoRealSolutions() {
        // Discriminant < 0 yields an empty list
        PriceModel pm = new PriceModel(50.0, 2.0);
        ProfitCalculator pc = new ProfitCalculator(pm, 10000.0, 5.0);

        List<Integer> actual = pc.findBreakEvenQuantities();
        assertTrue("No real break-even points should return an empty list",
                   actual.isEmpty());
    }

    // TODO: add tests for zero-slope and zero-variable-cost scenarios
    /**
     * When variableCost = 0, the optimum
     * x* = k / (2m), so with k=100, m=2 → 100/(4)=25.
     * Profit at x=25: revenue = 25*(100 - 2*25)=25*50=1250,
     * cost = fixedCost + 0*x = 50 → profit = 1250 - 50 = 1200.
     */
    @Test
    public void testZeroVariableCost() {
        PriceModel pm = new PriceModel(100.0, 2.0);
        ProfitCalculator pc = new ProfitCalculator(pm, 50.0, 0.0);

        // optimum should be 25
        assertEquals("Optimal x with zero variable cost should be 25",
                     25.0, pc.findMaxProfitQuantity(), 1e-6);

        // profit at 25 should be 1200
        assertEquals("Profit at x=25 with zero variable cost should be 1200",
                     1200.0, pc.profitAt(25), 1e-6);
    }

    /**
     * When m = 0 the analytic optimum is infinite,
     * but the implementation rounds and then clips to ≥0,
     * so we should get 0.
     */
    @Test
    public void testZeroSlopeReturnsZero() {
        PriceModel pm = new PriceModel(100.0, 0.0);
        ProfitCalculator pc = new ProfitCalculator(pm, 50.0, 10.0);

        int actual = pc.findMaxProfitQuantity();
        assertEquals("Expected optimal quantity to be 0 when slope m=0",
                     0, actual);
    }

}
