package SpaceObjects;

import java.awt.*;
/**
 * Makes it possible for planets and a spaceship to interact with each other
 *
 * @author Pavels Sorocenko
 * */
public interface CollisionBody {
    /**
     *  Unimplemented yet
     */
    boolean collide();
    void draw(Graphics g, double adjustedX, double adjustedY, double scale, double w, double h);

    double[] getPosition();
    double[] getVelocity();
    double[] getAcceleration();
    double getMass();
    String getName();
    double getRadius();
    double getFuelPerStep(double[] desVel);

    void setVelocity(double[] vel);
    void setPosition(double[] pos);
    void setAcceleration(double[] acc);




}
