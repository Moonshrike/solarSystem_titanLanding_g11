package Physics;

import java.util.Random;

public class StochasticWindModel {
    private double direction;
    private double speed;
    private Vector2D velocity;
    private Vector2D acceleration;
    private double timeStep;
    private Random random;

    public StochasticWindModel(double timeStep) {
        random = new Random();
        direction = random.nextDouble() * 360; // Initialize direction randomly between 0 and 360 degrees
        speed = Math.min(random.nextDouble() * 0.12 / 3600, 0.12 / 3600);
        velocity = calculateVelocity(); // Calculate initial velocity based on direction and speed
        acceleration = new Vector2D(0, 0); // Initialize acceleration as (0, 0) km/s^2
        this.timeStep = timeStep;
    }

    public void update() {
        // Generate random values for direction and speed changes
        double directionChange = random.nextDouble() * 10 - 5; // Random change between -5 and 5 degrees
        double speedChange = random.nextDouble() * 2 - 0.01;

        // Update direction and speed gradually over time step
        double directionIncrement = directionChange * timeStep;
        double speedIncrement = speedChange * timeStep;

        direction += directionIncrement;
        speed += speedIncrement;

        // Adjust direction within the range [0, 360)
        if (direction >= 360) {
            direction -= 360;
        } else if (direction < 0) {
            direction += 360;
        }

        // Limit speed to at most 0.12 km/s
        speed = Math.min(speed, 0.12 / 3600);

        // Update velocity based on direction and speed
        velocity = calculateVelocity();

        // Calculate acceleration based on velocity change
        Vector2D previousVelocity = velocity.subtract(calculateVelocity());
        acceleration = velocity.subtract(previousVelocity).divide(timeStep);
    }



    private Vector2D calculateVelocity() {
        // Calculate velocity components based on direction and speed
        double velocityX = speed * Math.cos(Math.toRadians(direction));
        double velocityY = speed * Math.sin(Math.toRadians(direction));
        return new Vector2D(velocityX, velocityY);
    }

    public double getDirection() {
        return direction;
    }

    public double getSpeed() {
        return speed;
    }

    public Vector2D getVelocity() {
        return velocity;
    }

    public Vector2D getAcceleration() {
        return acceleration;
    }

    public static void main(String[] args) {
        double timeStep = 1; // Time step in seconds
        StochasticWindModel windModel = new StochasticWindModel(timeStep);

        for (int i = 0; i < 100; i++) {
            windModel.update();
            System.out.println("Direction: " + windModel.getDirection() + " degrees");
            System.out.println("Speed: " + windModel.getSpeed() + " km/s");
            System.out.println("Velocity: (" + windModel.getVelocity().getX() + ", " +
                    windModel.getVelocity().getY() + ") km/s");
            System.out.println("Acceleration: (" + windModel.getAcceleration().getX() + ", " +
                    windModel.getAcceleration().getY() + ") km/s^2");
            System.out.println();
        }
    }
}
