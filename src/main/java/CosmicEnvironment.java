
import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class CosmicEnvironment extends JPanel { // the game will be implemented here
    final static int FRAME_WIDTH = 1200;
    final static  int FRAME_HEIGHT = 800;

    public static int time;

    public static void main(String[] args) {

        CosmicEnvironment game = new CosmicEnvironment();
        game.mainFrame();
    }

    public CosmicEnvironment() { // for now its empty
        this.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
        this.setBackground(Color.black);
    }

    public void mainFrame() {
        JFrame frame = new JFrame("Entity Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);

        CosmicEntityPanelEnv panel = new CosmicEntityPanelEnv();
        frame.add(panel);
        frame.setVisible(true);

        gameLoop(panel);

    }

    public static double getTime(){
//        System.out.println(time/(24*60));
        return (double) time /(24*60);
    }
    public void gameLoop(CosmicEntityPanelEnv panel) {
<<<<<<< HEAD
        for (time = 0; time < 750 * 24 * 60; time++) {
=======
        for (time = 0; time < 366 * 24 * 60*100; time++) {
>>>>>>> db6d19ac1e949a934509d5f88ec08c5be24eaae2

            panel.repaint(); // Redraw the panel

            // Move the entity
            panel.updateEntityPosition();
           // panel.getClosestDistance();

            if (time % (24*60) == 0) {
                System.out.println("It is the day No." + (time/(60*24)) + "!");
               // System.out.println(Arrays.toString(panel.getPositionsOfThePlanets()));
                Spaceship spaceship= (Spaceship) CosmicEntityPanelEnv.planetsList.get(CosmicEntityPanelEnv.planetsList.size()-1);
                System.out.println("Fuel consumed: "+ spaceship.getFuelConsumed() );

//                panel.getPositionsOfThePlanets();
//                panel.getClosestDistance();

            }

            try {
                Thread.sleep(0); // Pause for 50 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
