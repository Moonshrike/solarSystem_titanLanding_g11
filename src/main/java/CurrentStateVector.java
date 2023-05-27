package main.java;

public class CurrentStateVector {
    private double[][] state = new double[3][3];


    public CurrentStateVector(double[] acceleration, double[] velocity, double[] position){
        state[0] = acceleration;
        state[1] = velocity;
        state[2] = position;
    }

    public double[][] getState() {
        return state;
    }

    public void setState(double[][] state) {
        this.state = state;
    }
}
