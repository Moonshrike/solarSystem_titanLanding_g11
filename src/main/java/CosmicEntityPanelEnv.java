
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * The class CosmicEntityPanelEnv is created to draw the simulation
 */
public class CosmicEntityPanelEnv extends JPanel {
    final static double G = 6.6743e-20;
    final static GetData getData = new GetData();

    public static int timeStep = 1 * 60; // one minute

    public static CollisionBody spaceship;
    public static CollisionBody Titan;
    public static double[] spaceshipVelocity = {41, 39, 0} ; // unused to apply thrust

    public static ArrayList<CollisionBody> planetsList;

    Image backgroundImage;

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

        Titan = getData.getPlanet(GetData.PlanetName.TITAN);
//        spaceship = new Spaceship(new double[] {-1.48E+08,-27793270,3.37E+04}, new double[] {spaceshipVelocity[0],spaceshipVelocity[1],spaceshipVelocity[2]}, 50000,10, "Spaceship", image);
        spaceship = new Spaceship(new double[] {-1.48E+08,-27793270,3.37E+04}, new double[] {0,0,0}, 50000,10, "Spaceship", image);
//        SpacetripProcess.launch((Spaceship) spaceship);
//        planetsList.add(spaceship);
//        System.out.println(Arrays.toString(spaceship.getVelocity()));
        
    }
    /**
     *  paints the component
     * @param g - graphical parameter
     * */
    @Override
    public void paintComponents(Graphics g) {
        super.paintComponents(g);
        g.drawImage(backgroundImage, 0, 0, null);
    }


    public double[] getPositionsOfThePlanets() {
        double[] pos = null;

        System.out.print("The Earth's position is the following: ");

        CollisionBody Titan = planetsList.get(3);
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
     * */
    public void updateEntityPosition() {

//        NumericalMethods.improvedEulersMethod(1);
        AdamsMoulton.implAdamsMoulton(timeStep);
//        SpacetripProcess.thrustToStop((Spaceship) spaceship);
       // SpacetripProcess.

//        System.out.println(Arrays.toString(spaceship.getVelocity()));


//        RungeKutta.rungeKutta4(60*60);

    }

    public void getClosestDistance() {

//        CollisionBody spaceship;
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
