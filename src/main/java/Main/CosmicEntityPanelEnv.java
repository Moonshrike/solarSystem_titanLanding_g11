package Main;


import Physics.PhysicsState;
import Solvers.*;
import SpaceObjects.*;
import Physics.SpacetripProcess;
import SpaceshipBehavior.SpaceshipTrajectory;


import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

import static Main.CosmicEnvironment.FRAME_HEIGHT;
import static Main.CosmicEnvironment.FRAME_WIDTH;

/**
 * The class Controller.CosmicEntityPanelEnv is created to draw the simulation
 */
public class CosmicEntityPanelEnv extends JPanel {
    final static double G = 6.6743e-20;
    public final static GetData getData = new GetData();

    public static double timeStep = 1 * 60; // one minute

    public static CollisionBody spaceship;
    public static CollisionBody Titan;
    public static double[] spaceshipVelocity = {41, 39, 0} ; // unused to apply thrust

    public static ArrayList<CollisionBody> planetsList;

    static BufferedImage backGround;

    // EulerSolver pos;

    public double closestDistance = 1605599076; // initial distance between Titan and the spaceship
    public boolean closestDistanceReached = false;

    public CosmicEntityPanelEnv() {

        // this.pos = new EulerSolver();

        planetsList = new GetData().getPlanetList();

        BufferedImage image = null;
        try {
            // Read image from file
            image = ImageIO.read(new File("src/main/resources/Banana.png"));
        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }


        try {
             backGround = ImageIO.read(new File("src/main/resources/backGroundStars.png"));
        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }

        Titan = getData.getPlanet(GetData.PlanetName.TITAN);

        spaceship = new Spaceship(new double[] {-1.48E+08,-27793270,3.37E+04}, new double[] {0,0,0}, 50000,6, "Model.Spaceship", image);
        SpacetripProcess.launch((Spaceship) spaceship);
        planetsList.add(spaceship);

        for (int i = 0; i < planetsList.size(); i++) { // getting initial acceleration
            planetsList.get(i).setAcceleration(PhysicsState.getAccelerationVector(planetsList.get(i)));
        }

    }
    /**
     *  paints the component
     *
     * @param g - graphical parameter
     * */


    @Override
    public void paintComponents(Graphics g) {
        super.paintComponents(g);
        g.drawImage(backGround, 0, 0, getWidth(), getHeight(), this);
    }


    public double[] getPositionsOfThePlanets() {
        double[] pos = null;

        System.out.print("The Titan position is the following: ");

        CollisionBody Titan = planetsList.get(8);
        pos = Titan.getPosition();
        System.out.println(" " + Arrays.toString(pos));
        return pos;
    }



    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);

        for(CollisionBody p : planetsList) {
            p.draw(g);
        }
    }

    /**
     *  Method that passes methods that capable of changing the state of
     *  the objects
     *
     * */
    public void updateEntityPosition() {

//        RungeKutta.implRungeKutta4(timeStep);
        EulerSolvers.update(timeStep);
//        TaylorsSeries.taylorsSeriesSecond(timeStep);

        SpaceshipTrajectory.flight(spaceship);

        SpacetripProcess.thrustToStop((Spaceship) spaceship);



    }

    public void getClosestDistance() {


        CollisionBody Titan = planetsList.get(8);
        double[] pos = Titan.getPosition();

        double newDistance = Math.sqrt(Math.pow(spaceship.getPosition()[0] - pos[0], 2)
                + Math.pow(spaceship.getPosition()[1] - pos[1], 2)
                + Math.pow(spaceship.getPosition()[2] - pos[2], 2));

        if (newDistance < closestDistance) {
            closestDistance = newDistance;
        } else{
            closestDistanceReached = true;
        }
        System.out.println(newDistance);
    }

    public void init(double[] velocity) {

        planetsList = new GetData().getPlanetList();
        spaceship.setPosition(new double[] {-1.48E+08,-27793270,3.37E+04});
        spaceship.setVelocity(velocity);
        planetsList.add(spaceship);
        closestDistanceReached = false;
        closestDistance = 1605599076;
    }
}
