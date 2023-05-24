package main.java;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/**
 * The class CosmicEntityPanelEnv is created to store celestial objects and
 * manipulate them
 */
public class CosmicEntityPanelEnv extends JPanel {
    final static double G = 6.6743e-20;
    final PlanetFactory planetFactory = new PlanetFactory();

    public static CollisionBody spaceship;


    public static ArrayList<CollisionBody> planetsList;

    Image backgroundImage;

    // EulerSolver pos;

    public double closestDistance = 1605599076; // initial distance between Titan and the spaceship

    public CosmicEntityPanelEnv() {
        // this.pos = new EulerSolver();

        planetsList = new PlanetFactory().getPlanetList();

        BufferedImage image = null;
        try {
            // Read image from file
            image = ImageIO.read(new File("src/main/resources/Banana.png"));
        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        }

        spaceship = new Spaceship(new double[] {-1.48E+08,-27793270,3.37E+04}, new double[] {41,39,0}, 50000,10, "Spaceship", image);
        planetsList.add(spaceship);
    }

    @Override
    public void paintComponents(Graphics g) {
        super.paintComponents(g);
        g.drawImage(backgroundImage, 0, 0, null);
    }


    public double[] getPositionsOfThePlanets() {
        double[] pos = null;

        System.out.println("The Sun position is the following: ");

        Planet Sun = planetFactory.getPlanet(PlanetFactory.PlanetName.SUN);
        pos = Sun.getPosition();

        return pos;
    }



    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);

        for(CollisionBody p : planetsList) {
            p.draw(g);
        }
    }

    public void updateEntityPosition() {

        NumericalMethods.improvedEulersMethod( 60);

//        RungeKutta.rungeKutta4(60*60);

    }

    public void getClosestDistance() {

//        CollisionBody spaceship;
        CollisionBody Titan = planetFactory.getPlanet(PlanetFactory.PlanetName.TITAN);


        double newDistance = Math.sqrt(Math.pow(spaceship.getPosition()[0] - Titan.getPosition()[0], 2)
                + Math.pow(spaceship.getPosition()[1] - Titan.getPosition()[1], 2)
                + Math.pow(spaceship.getPosition()[2] - Titan.getPosition()[2], 2));

        if (newDistance < closestDistance) {
            closestDistance = newDistance;
            System.out.println(closestDistance);
        }

        // System.out.println(newDistance);
    }

}
