package main.java;

import java.awt.*;

public interface CollisionBody {

    boolean collide();
    void draw(Graphics g);

    double[] getPosition();
    double getMass();
    String getName();
    double getRadius();

    double[] getVelocity();
    void setVelocity(double[] vel);
    void setPosition(double[] pos);




}
