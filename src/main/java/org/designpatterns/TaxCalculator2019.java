package org.designpatterns;

public class TaxCalculator2019 implements TaxCalculator {
    @Override
    public float calculateTax() {
        return 0; // return noting but 0
    }
    public float calculateInstance(float initialTax) {
        return initialTax; // return of the value
    }
}
