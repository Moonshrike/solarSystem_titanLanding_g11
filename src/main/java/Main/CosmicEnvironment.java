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
    public final static int FRAME_WIDTH = 1920;
    public final static  int FRAME_HEIGHT = 1080;

    public static int time;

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
     *  Gets the time of the simulation in days
     *
     * @return time - time of the simulation in days
     * */
    public static double getTime(){

        return (double) time /(24*60);
    }
    /**
     * initialization of the game loop
     *
     * @param panel - teh information about the space is here
     * */
    public void gameLoop(CosmicEntityPanelEnv panel) {
        for (time = 0; time < 731 * 24 * 60; time++) {

            panel.repaint(); // Redraw the panel

            // Move the entity
            panel.updateEntityPosition();
           // panel.getClosestDistance();

            if (time % (24*60) == 0) {
                System.out.println("It is the day No." + (time/(60*24)) + "!");
                Spaceship spaceship= (Spaceship) CosmicEntityPanelEnv.planetsList.get(CosmicEntityPanelEnv.planetsList.size()-1);
                System.out.println("Fuel consumed: "+ spaceship.getFuelConsumed() );

            }

            try {
                Thread.sleep(0); // Pause for 50 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
