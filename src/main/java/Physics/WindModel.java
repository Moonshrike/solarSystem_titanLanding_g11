package Physics;

import java.util.Random;

public class WindModel {
    private static final int UP = 0;
    private static final int DOWN = 1;
    private static final int LEFT = 2;
    private static final int RIGHT = 3;

    private int currentDirection;
    private double windSpeed;
    private double positionX;
    private double positionY;
    private double velocityX;
    private double velocityY;
    private final Random random;

    public WindModel(double initialWindSpeed) {
        currentDirection = UP;
        windSpeed = initialWindSpeed;

        //the position values can be changed
        positionX = 0.0;
        positionY = 0.0;

        velocityX = 0.0;
        velocityY = 0.0;

        random = new Random();
    }

    public void changeWindSpeed(double newWindSpeed) {
        windSpeed = Math.min(newWindSpeed, 1.3);  //maximum speed allowed is 1.3 km/s
    }

    public void generateNextDirection() {
        currentDirection = random.nextInt(4); // Generates a random number between 0 and 3
    }

    public void generateRandomSpeedChange() {
        double randomSpeedChange = 0.1 + random.nextDouble() * 1.2; // speed changes randomly between 0.1 and 1.3 km/s
        changeWindSpeed(randomSpeedChange);
    }

    public void calculateVelocity() {
        // Calculate velocity based on wind speed and direction
        double velocityMagnitude = windSpeed;

        switch (currentDirection) {
            case UP -> velocityY = velocityMagnitude;
            case DOWN -> velocityY = -velocityMagnitude;
            case LEFT -> velocityX = -velocityMagnitude;
            case RIGHT -> velocityX = velocityMagnitude;
        }

        positionX += velocityX;
        positionY += velocityY;
    }

    public void simulateWind() {
        while (true) {
            generateNextDirection();
            generateRandomSpeedChange();
            calculateVelocity();
            System.out.println("Wind direction: " + directionToString(currentDirection));
            System.out.println("Wind speed: " + windSpeed);
            System.out.println("Position (X, Y): (" + positionX + ", " + positionY + ")");
            System.out.println("Velocity (X, Y): (" + velocityX + ", " + velocityY + ")");
            System.out.println("----------------------");

            try {
                Thread.sleep(1000); // Wait for 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private String directionToString(int direction) {
        return switch (direction) {
            case UP -> "Up";
            case DOWN -> "Down";
            case LEFT -> "Left";
            case RIGHT -> "Right";
            default -> "Unknown";
        };
    }

    public static void main(String[] args) {
        WindModel windModel = new WindModel(1.0); // Initial wind speed of 1.0 km/s
        windModel.simulateWind(); // Simulate wind indefinitely
    }
}
