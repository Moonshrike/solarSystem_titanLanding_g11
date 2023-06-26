package Main;

import Controllers.SigmaFeedbackController;
import Physics.PhysicsState;
import Physics.StochasticWindModel;
import Solvers.EulerSolvers;
import Solvers.RungeKutta;
import SpaceObjects.CollisionBody;
import Controllers.LandingModule;
import SpaceObjects.Planet;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

public class LandingPhase {
    private static final double timeStep = 0.1;

    private static final int FRAME_WIDTH = 1280;
    private static final int FRAME_HEIGHT = 720;

    public static ArrayList<CollisionBody> planetsList;

    public static boolean landed = false;


    public void createFrame() {
        JFrame frame = new JFrame("Secondary Simulation");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);

        // Create the landing panel
        LandingPanel landingPanel = new LandingPanel();
        frame.add(landingPanel);

        frame.setVisible(true);
        startSimulation(landingPanel);
    }

    public void startSimulation(LandingPanel landingPanel) {


        // Start the secondary simulation loop
        while (true) {
            // Update the secondary simulation logic
            // ...
            if (landed) break;
            // Repaint the landing panel
            landingPanel.repaint();

            landingPanel.updateEntityPosition();

            // Delay the simulation for a desired interval (e.g., using Thread.sleep())
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            // Check the condition for the secondary simulation to continue
            // ...
        }
    }


    private class LandingPanel extends JPanel {
        public static double cameraX; // X-coordinate of the camera
        public static double cameraY; // Y-coordinate of the camera
        private BufferedImage saturnImage;
        private BufferedImage titanImage;
        private BufferedImage bananaImage;
        private CollisionBody titan;
        private CollisionBody saturn;
        private LandingModule newSpaceship;
        private CollisionBody spaceship;

        private SigmaFeedbackController sigmaControl;

        CollisionBody newTitan;

        private ArrayList<CollisionBody> newObjectlist = new ArrayList<>();

        public LandingPanel() {
            try {
                // Load the images for Saturn and Titan
                saturnImage = null;
                titanImage = ImageIO.read(new File("src/main/resources/Titan.png"));
                bananaImage = ImageIO.read(new File("src/main/resources/Banana.png"));
            } catch (IOException e) {
                e.printStackTrace();
            }

            CollisionBody titan = CosmicEntityPanelEnv.planetsList.get(8);
            CollisionBody saturn = CosmicEntityPanelEnv.planetsList.get(7);


            double angleToAdjustPos = Math.acos((CosmicEntityPanelEnv.spaceship.getPosition()[0] * titan.getPosition()[0] + CosmicEntityPanelEnv.spaceship.getPosition()[1] * titan.getPosition()[1]) / (PhysicsState.magnitude(CosmicEntityPanelEnv.spaceship.getPosition()) * PhysicsState.magnitude(titan.getPosition())));

            double posX = titan.getPosition()[0] + (titan.getPosition()[0] - CosmicEntityPanelEnv.spaceship.getPosition()[0]) / (Math.abs(titan.getPosition()[0] - CosmicEntityPanelEnv.spaceship.getPosition()[0])) * 5000 * Math.pow(Math.cos(angleToAdjustPos), 2);
            double posY = titan.getPosition()[1] + (titan.getPosition()[1] - CosmicEntityPanelEnv.spaceship.getPosition()[1]) / (Math.abs(titan.getPosition()[1] - CosmicEntityPanelEnv.spaceship.getPosition()[1])) * 5000 * Math.pow(Math.sin(angleToAdjustPos), 2);


            newTitan = new Planet(new double[]{titan.getPosition()[0], titan.getPosition()[1]}, new double[]{titan.getVelocity()[0], titan.getVelocity()[1]}, titan.getMass(), 270, titan.getName(), titanImage);
            CollisionBody newSaturn = new Planet(new double[]{saturn.getPosition()[0], saturn.getPosition()[1]}, new double[]{saturn.getVelocity()[0], saturn.getVelocity()[1]}, saturn.getMass(), 270 * 22, saturn.getName(), saturnImage);
            newSpaceship = new LandingModule(new double[]{posX, posY}, new double[]{0, 0}, CosmicEntityPanelEnv.spaceship.getMass(), 15, CosmicEntityPanelEnv.spaceship.getName(), bananaImage, Math.PI / 2);
            newObjectlist.add(newTitan);
            newObjectlist.add(newSaturn);

            newObjectlist.add(newSpaceship);

            for (CollisionBody collisionBody : newObjectlist) { // getting initial acceleration
                collisionBody.setAcceleration(PhysicsState.getAccelerationVector(collisionBody, newObjectlist));
            }

            double orbitingVel = Math.sqrt(CosmicEntityPanelEnv.G * (newObjectlist.get(0).getMass()) / PhysicsState.euclideanDist(newObjectlist.get(0).getPosition(), newObjectlist.get(2).getPosition()));
            double angleToRotate = Math.atan(PhysicsState.magnitude(new double[]{newObjectlist.get(2).getPosition()[1], newObjectlist.get(0).getPosition()[1]}) / PhysicsState.magnitude(new double[]{newObjectlist.get(2).getPosition()[0], newObjectlist.get(0).getPosition()[0]}));

            double velDecomposeX = orbitingVel * -Math.cos(angleToRotate);
            double velDecomposeY = orbitingVel * Math.sin(angleToRotate);

            newObjectlist.get(2).setVelocity(new double[]{0, 0});
            StochasticWindModel windModel = new StochasticWindModel(timeStep);
            sigmaControl = new SigmaFeedbackController(newObjectlist.get(2), windModel);
        }


        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            this.setBackground(Color.BLACK);
            // Calculate the camera position to center it around the spaceship
            cameraX = newSpaceship.getPosition()[0] - FRAME_WIDTH / 2;
            cameraY = newSpaceship.getPosition()[1] - FRAME_HEIGHT / 2;

            Graphics2D g2d = (Graphics2D) g;

            // Set rendering hints for smooth graphics (optional)
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            for (CollisionBody collisionBody : newObjectlist) {
                collisionBody.draw(g2d, collisionBody.getPosition()[0] - cameraX, collisionBody.getPosition()[1] - cameraY, 9, FRAME_WIDTH, FRAME_HEIGHT);
            }
        }

        public void updateEntityPosition() {
            // Create an instance of the StochasticWindModel
            double timeStep = 1; // Time step in seconds
            StochasticWindModel windModel = new StochasticWindModel(timeStep);

            // Create an instance of the SigmaFeedbackController with the spaceship and wind model
            SigmaFeedbackController controller = new SigmaFeedbackController(spaceship, windModel);
            //RungeKutta.update(timeStep,newObjectlist);
            EulerSolvers.update(timeStep, newObjectlist);
            sigmaControl.landing((LandingModule) newObjectlist.get(2), newObjectlist.get(0), timeStep);
            System.out.println(Arrays.toString(sigmaControl.distanceToSurface(newObjectlist.get(0), newObjectlist.get(2))));
        }

    }

}
