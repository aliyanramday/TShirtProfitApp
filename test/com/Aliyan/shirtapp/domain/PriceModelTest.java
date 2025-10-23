package com.Aliyan.shirtapp.domain;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

/**
 * Unit tests for PriceModel.
 */
public class PriceModelTest {

    private PriceModel model;

    @Before
    public void setUp() {
        model = new PriceModel(100.0, 2.0);
    }

    @Test
    public void testBasicLinearPricing() {
        assertEquals("Price at x=10 should be 80.0",
                     80.0, model.priceAt(10), 1e-6);
    }

    @Test
    public void testZeroQuantity() {
        PriceModel pm = new PriceModel(75.0, 5.0);
        assertEquals("Price at x=0 should equal intercept k",
                     75.0, pm.priceAt(0), 1e-6);
    }

    @Test
    public void testNegativeQuantity() {
        // current implementation allows negative x
        assertEquals("Price at x=-5 should be 100 - 2*(-5) = 110",
                     110.0, model.priceAt(-5), 1e-6);
    }

    @Test
    public void testZeroSlope() {
        PriceModel flat = new PriceModel(50.0, 0.0);
        assertEquals("With m=0, priceAt(x) should always be 50",
                     50.0, flat.priceAt(123), 1e-6);
    }

    @Test
    public void testLargeQuantityProducesNegativePrice() {
        PriceModel pm = new PriceModel(10.0, 5.0);
        assertEquals("10 - 5*5 = -15",
                     -15.0, pm.priceAt(5), 1e-6);
    }
}
