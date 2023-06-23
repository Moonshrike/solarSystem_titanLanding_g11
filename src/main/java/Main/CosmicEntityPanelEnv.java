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

import static Main.CosmicEnvironment.getDay;

/**
 * The class Controller.CosmicEntityPanelEnv is created to draw the simulation
 */
public class CosmicEntityPanelEnv extends JPanel {


    public static double cameraX; // X-coordinate of the camera
    public static double cameraY; // Y-coordinate of the camera

    final static double G = 6.6743e-20;
    public final static GetData getData = new GetData();

    public static double timeStep = 60; // one minute

    public static CollisionBody spaceship;
    public static CollisionBody Titan;
    public static double[] spaceshipVelocity = {41, 39, 0} ; // unused to apply thrust

    public static ArrayList<CollisionBody> planetsList;

    public static boolean needTitanBeReached = true;
    public static boolean needEarthBeReached = false;
    public static boolean isSimulationFinished = false;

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

        Titan = getData.getPlanet(GetData.PlanetName.TITAN);

        spaceship = new Spaceship(new double[] {-1.48E+08,-27793270,3.37E+04}, new double[] {0,0,0}, 50000,6, "Model.Spaceship", image);
        SpacetripProcess.launch((Spaceship) spaceship);
        planetsList.add(spaceship);

        for (CollisionBody collisionBody : planetsList) { // getting initial acceleration
            collisionBody.setAcceleration(PhysicsState.getAccelerationVector(collisionBody));
        }

    }

    public double[] getPositionsOfThePlanets() {
        double[] pos;

        System.out.print("The Titan position is the following: ");

        CollisionBody Titan = planetsList.get(8);
        pos = Titan.getPosition();
        System.out.println(" " + Arrays.toString(pos));
        return pos;
    }
    public void updateCameraPosition() {
        double spaceshipX = spaceship.getPosition()[0];
        double spaceshipY = spaceship.getPosition()[1];

        // Calculate the difference between spaceship and camera coordinates
        double dx = spaceshipX - cameraX;
        double dy = spaceshipY - cameraY;

        // Adjust camera position towards the spaceship
        // Adjust this value to control camera speed
        double CAMERA_SPEED = 0.1;

        cameraX += dx * CAMERA_SPEED;
        cameraY += dy * CAMERA_SPEED;
    }


    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);

        // Calculate the scaling factor based on the zoom level
        // Adjust this value to control the zooming behavior
        double zoomLevel = 1.0; // Default zoom level
        double MAX_ZOOM_LEVEL = 2.0; // Maximum zoom level

        // Calculate the distance between the spaceship and Titan
        double distanceToTitan = getDistToDesiredPlanet(8);

        // Set the zoom level based on the distance to Titan
        // Adjust these values to control the zoom behavior
        double MIN_ZOOM_DISTANCE = 1E8; // Minimum distance for zooming to start
        double MAX_ZOOM_DISTANCE = 1E7; // Maximum distance for maximum zoom

        if (distanceToTitan < MIN_ZOOM_DISTANCE) {
            zoomLevel = 1.0 + (MAX_ZOOM_LEVEL - 1.0) * (1.0 - (distanceToTitan - MAX_ZOOM_DISTANCE) / (MIN_ZOOM_DISTANCE - MAX_ZOOM_DISTANCE));
        }

        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);

        // Translate the graphics context to the center of the panel
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        int centerX = panelWidth / 2;
        int centerY = panelHeight / 2;
        g2d.translate(centerX, centerY);

        // Scale the graphics context based on the zoom level
        g2d.scale(zoomLevel, zoomLevel);

        // Translate back to the original coordinates
        g2d.translate(-centerX, -centerY);

        for (CollisionBody p : planetsList) {
            // Adjust the position of each object based on camera coordinates
            double adjustedX = p.getPosition()[0] - cameraX;
            double adjustedY = p.getPosition()[1] - cameraY;

            // Draw the adjusted position of the object
            p.draw(g, adjustedX, adjustedY, 3000000);

            // Display the day on the panel
            int currentDay = getDay();
            g.setColor(Color.white);
            g.drawString("Day No. " + currentDay, 10, 20);

            // Display the fuel consumed on the panel
            Spaceship spaceship = (Spaceship) planetsList.get(planetsList.size() - 1);
            double fuelConsumed = spaceship.getFuelConsumed();
            g.drawString("Fuel consumed: " + fuelConsumed, 10, 40);
        }
    }


    /**
     *  Method that passes methods that capable of changing the state of
     *  the objects
     * */
    public void updateEntityPosition() {

        //RungeKutta.implRungeKutta4(timeStep);
       EulerSolvers.update(timeStep, planetsList);

        SpaceshipTrajectory.flight((Spaceship) spaceship);

        SpacetripProcess.thrustToStop((Spaceship) spaceship);

        updateCameraPosition();

    }

    public static double getDistToDesiredPlanet(int planetNumber) { // 8 for titan, 3 for earth


        CollisionBody planet = planetsList.get(planetNumber);
        double[] pos = planet.getPosition();

        return Math.sqrt(Math.pow(spaceship.getPosition()[0] - pos[0], 2)
                + Math.pow(spaceship.getPosition()[1] - pos[1], 2)
                + Math.pow(spaceship.getPosition()[2] - pos[2], 2));
    }
    public static double[] getDistToDesiredPlanetInArray(int planetNumber) { // 8 for titan, 3 for earth


        CollisionBody planet = planetsList.get(planetNumber);
        double[] pos = planet.getPosition();

        return new double[] {spaceship.getPosition()[0] - pos[0], spaceship.getPosition()[1] - pos[1], spaceship.getPosition()[2] - pos[2]};
    }

//    public static double getDistToEarth() {
//
//
//        CollisionBody Earth = planetsList.get(3);
//        double[] pos = Earth.getPosition();
//
//        return Math.sqrt(Math.pow(spaceship.getPosition()[0] - pos[0], 2)
//                + Math.pow(spaceship.getPosition()[1] - pos[1], 2)
//                + Math.pow(spaceship.getPosition()[2] - pos[2], 2));
//    }
    public static double[] getDistanceSpaceshipTitan2D(){
        double[] distance=new double[2];
        CollisionBody Titan = planetsList.get(8);
        double[] pos = Titan.getPosition();
        distance[0]= pos[0]-spaceship.getPosition()[0];
        distance[1]=pos[1]-spaceship.getPosition()[1];

        return distance;
    }
}
