package Solvers;

import java.util.Arrays;

public class DoubleVector {
    private double[] values;

    public DoubleVector(double[] values) {
        this.values = values;
    }

    public double[] getValues() {
        return values;
    }

    public void setValues(double[] values) {
        this.values = values;
    }

    public DoubleVector scalarMultiplication(double scalar) {
        double[] result = new double[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = values[i] * scalar;
        }
        return new DoubleVector(result);
    }

    public DoubleVector addition(DoubleVector otherVector) {
        if (values.length != otherVector.values.length) {
            throw new IllegalArgumentException("Vector dimensions do not match.");
        }

        double[] result = new double[values.length];
        for (int i = 0; i < values.length; i++) {
            result[i] = values[i] + otherVector.values[i];
        }
        return new DoubleVector(result);
    }

    @Override
    public String toString() {
        return "DoubleVector{" +
                "values=" + Arrays.toString(values) +
                '}';
    }
}


