package Physics;

import java.util.Random;

public class WindModel {
    private static final int UP = 0;
    private static final int DOWN = 1;
    private static final int LEFT = 2;
    private static final int RIGHT = 3;

    private int currentDirection;
    private double windSpeed;
    private double accelerationX;
    private double accelerationY;
    private final Random random;

    public WindModel(double initialWindSpeed) {
        currentDirection = UP;
        windSpeed = initialWindSpeed;

        accelerationX = 0.0;
        accelerationY = 0.0;

        random = new Random();
    }

    public void changeWindSpeed(double newWindSpeed) {
        windSpeed = Math.min(newWindSpeed, 0.12);  // maximum speed allowed is 0.12 km/s
    }

    public void generateNextDirection() {
        currentDirection = random.nextInt(4); // Generates a random number between 0 and 3
    }

    public void generateRandomSpeedChange() {
        double randomSpeedChange = 0.0003 + random.nextDouble() * 0.12; // speed changes randomly between 0.0003 and 0.12 km/s
        changeWindSpeed(randomSpeedChange);
    }

    public void calculateAcceleration() {
        // Calculate acceleration based on wind speed and direction
        double accelerationMagnitude = windSpeed;

        switch (currentDirection) {
            case UP -> {
                accelerationX = 0.0;
                accelerationY = accelerationMagnitude;
            }
            case DOWN -> {
                accelerationX = 0.0;
                accelerationY = -accelerationMagnitude;
            }
            case LEFT -> {
                accelerationX = -accelerationMagnitude;
                accelerationY = 0.0;
            }
            case RIGHT -> {
                accelerationX = accelerationMagnitude;
                accelerationY = 0.0;
            }
        }
    }

    public double[] getAcceleration() {
        return new double[]{accelerationX, accelerationY};
    }

    public void simulateWind() {
        while (true) {
            generateNextDirection();
            generateRandomSpeedChange();
            calculateAcceleration();

            double[] acceleration = getAcceleration();
            System.out.println("Acceleration (X, Y): (" + acceleration[0] + ", " + acceleration[1] + ")");

            try {
                Thread.sleep(1000); // Wait for 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
