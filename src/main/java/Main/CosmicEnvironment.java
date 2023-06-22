package Main;


import javax.swing.*;
import java.awt.*;

import static Main.CosmicEntityPanelEnv.getDistToDesiredPlanet;
import static Main.CosmicEntityPanelEnv.needTitanBeReached;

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
    public final int endOfSimulation = 731 * 24 * 60 * 60; // in seconds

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
        boolean secondarySimulationStarted = false;
        while (time < endOfSimulation) {

            if(CosmicEntityPanelEnv.isSimulationFinished){
                break;
            }

            panel.repaint(); // Redraw the panel

            // Move the entity
            panel.updateEntityPosition();

            if (needTitanBeReached && getDistToDesiredPlanet(8) <= 20000) {
                LandingPhase secondarySimulationFrame = new LandingPhase();
                secondarySimulationFrame.startSimulation();
                break;
            }


            try {
                Thread.sleep(0); // Pause for <millis> milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            time += (CosmicEntityPanelEnv.timeStep);

        }

    }
}