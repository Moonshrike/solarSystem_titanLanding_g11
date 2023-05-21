package main.java;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/**
 * The class CosmicEntityPanelEnv is created to store celestial objects and
 * manipulate them
 */
public class CosmicEntityPanelEnv extends JPanel {
    final static double G = 6.6743e-20;
    Planet Sun;
    Planet Mercury;
    Planet Venus;
    Planet Earth;
    Planet Moon;
    Planet Mars;
    Planet Jupiter;
    Planet Saturn;
    Planet Titan;
    Planet Neptune;
    Planet Uranus;
    Planet spaceship;
    static ArrayList<Planet> planetsList;

    /////////////////
    Image imgSun;
    Image imgMercury;
    Image imgVenus;
    Image imgEarth;
    Image imgMoon;
    Image imgMars;
    Image imgJupiter;
    Image imgSaturn;
    Image imgTitan;
    Image imgNeptune;
    Image imgUranus;
    Image imgSpaceShip;

    Image backgroundImage;

    // EulerSolver pos;

    public double closestDistance = 1605599076; // initial distance between Titan and the spaceship

    public CosmicEntityPanelEnv() {
        // this.pos = new EulerSolver();

        try {
            Sun = new GetData().getDataPlanet(GetData.PlanetName.SUN);
            Mercury = new GetData().getDataPlanet(GetData.PlanetName.MERCURY);
            Venus = new GetData().getDataPlanet(GetData.PlanetName.VENUS);
            Earth = new GetData().getDataPlanet(GetData.PlanetName.EARTH);
            Moon = new GetData().getDataPlanet(GetData.PlanetName.MOON);
            Mars = new GetData().getDataPlanet(GetData.PlanetName.MARS);
            Jupiter = new GetData().getDataPlanet(GetData.PlanetName.JUPITER);
            Saturn = new GetData().getDataPlanet(GetData.PlanetName.SATURN);
            Titan = new GetData().getDataPlanet(GetData.PlanetName.TITAN);
            Neptune = new GetData().getDataPlanet(GetData.PlanetName.NEPTUNE);
            Uranus = new GetData().getDataPlanet(GetData.PlanetName.URANUS);
            // -2.78E+07 + 6730 = -27793270
            spaceship = new GetData().getDataPlanet(GetData.PlanetName.SPACESHIP);
        } catch (IOException e) {
            e.printStackTrace();
        }  


        planetsList = new ArrayList<>();
        planetsList.add(Sun);
        planetsList.add(Mercury);
        planetsList.add(Venus);
        planetsList.add(Earth);
        planetsList.add(Moon);
        planetsList.add(Mars);
        planetsList.add(Jupiter);
        planetsList.add(Saturn);
        planetsList.add(Titan);
        planetsList.add(Neptune);
        planetsList.add(Uranus);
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

        pos = Sun.getPosition();

        return pos;
    }

    public void implementationOfNumericalMethod(int nrSteps, double timeStep) {

        for (int i = 0; i < nrSteps; i++) {// in this loop the velocity and position of the planet is calculated for
                                           // each time step
            ArrayList<Planet> newPos = null;
            newPos = (ArrayList<Planet>) planetsList.clone();

            for (int j = 0; j < planetsList.size(); j++) {

                // Calculate new positions for each planet
                Planet planets = planetsList.get(j);
                Planet planetscopy = newPos.get(j);

                double[] acceleration = PhysicsState.getAccelerationVector(planets); // we need the acceleration here

                // Calculate the new velocity
                double[] newVelocity = NumericalMethods.improvedEulersMethod(planetscopy.getVelocity(), acceleration, timeStep);

                planetscopy.setVelocity(newVelocity);

                // Calculate the new position
                double[] newPosition = NumericalMethods.improvedEulersMethod(planetscopy.getPosition(),
                        planetscopy.getVelocity(),
                        timeStep);

                planetscopy.setPosition(newPosition);

                // planetsList = newPos;

                // planets.setPosition(newPosition);
                // planets.move(newVelocity[0], newVelocity[1], timeStep);

                // Print new position for planets

                // System.out.printf("Planet %s position: (%.2f, %.2f, %.2f)\n",
                // planets.getName(), newPosition[0] , newPosition[1], newPosition[2]);
            }

            planetsList = (ArrayList<Planet>) newPos.clone();
            // System.out.println(Arrays.toString(spaceship.getVelocity()));
            getClosestDistance();

        }
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        this.setBackground(Color.black);

        Sun.draw(g);
        Earth.draw(g);
        Venus.draw(g);
        Moon.draw(g);
        Mars.draw(g);
        Mercury.draw(g);
        Jupiter.draw(g);
        Uranus.draw(g);
        Titan.draw(g);
        Saturn.draw(g);
        Neptune.draw(g);
        spaceship.draw(g);
    }

    public void updateEntityPosition() {

        implementationOfNumericalMethod(1, 60 * 60 * 24);

        // double[] positionArr=getPositionVector(planets, 14*24*60*60);
        // planets.getPosition()[0]=positionArr[0];
        // planets.getPosition()[1]=positionArr[1];

    }

    public void getClosestDistance() {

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
