package Main;

import SpaceObjects.Spaceship;

import javax.swing.*;
import java.awt.*;

/**
 * It is the main runnable class, that invokes all the methods and entities
 *
 * @author Alexandru Valah, Pavels Sorocenko
 * */

public class CosmicEnvironment extends JPanel { // the game will be implemented here

    /**
     * Frame dimensions
     * */
    public final static int FRAME_WIDTH = 1280;
    public final static  int FRAME_HEIGHT = 720;

    public static int time = 0; // in seconds
    public final int endOfSimulation = 365 * 24 * 60 * 60; // in seconds

    public static void main(String[] args) {

        CosmicEnvironment game = new CosmicEnvironment();
        game.mainFrame();
    }

    public CosmicEnvironment() { // for now its empty
        this.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));

    }
    /**
     * Creation of main frame
     * */
    public void mainFrame() {
        JFrame frame = new JFrame("Entity Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);

        CosmicEntityPanelEnv panel = new CosmicEntityPanelEnv();
        frame.add(panel);
        frame.setVisible(true);

        gameLoop(panel);

    }
    /**
     *  Gets the time of the simulation in seconds
     *
     * @return time - time of the simulation in seconds
     * */
    public static double getTime(){

        return time;
    }
    /**
     *  Gets the time of the simulation in days
     * */
    public static int getDay(){
        return time/(24 * 60 * 60);
    }
    /**
     * initialization of the game loop
     *
     * @param panel - the information about the space is here
     * */
    public void gameLoop(CosmicEntityPanelEnv panel) {
        Spaceship spaceship= (Spaceship) CosmicEntityPanelEnv.planetsList.get(CosmicEntityPanelEnv.planetsList.size()-1);

        while (time < endOfSimulation) {

            panel.repaint(); // Redraw the panel

            // Move the entity
            panel.updateEntityPosition();
           // panel.getClosestDistance();

            if (getTime()%(24 * 60 * 60) == 0) {
                System.out.println("It is the day No." + getDay() + "!");
//                System.out.println("Fuel consumed: "+ spaceship.getFuelConsumed() );
//                System.out.println(CosmicEntityPanelEnv.getClosestDistance());

            }

            try {
            
                Thread.sleep(0); // Pause for <millis> milliseconds

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            time += (CosmicEntityPanelEnv.timeStep);

        }
        System.out.println("Fuel consumed: "+ spaceship.getFuelConsumed() );
    }
}
