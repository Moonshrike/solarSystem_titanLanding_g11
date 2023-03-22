

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class CosmicEnvironment extends JPanel { // the game will be implemented here
    final static int FRAME_WIDTH = 1200;
    final static int FRAME_HEIGHT = 800;
    private EulerSolver solver = new EulerSolver();

    //    private CosmicEntity Sun = new CosmicEntity(0, 0, 100, 100, "src/main/resources/phase1/suntest.png");
    public static void main(String[] args) {

        CosmicEnvironment game = new CosmicEnvironment();
        game.mainFrame();
        game.runSimulation();

    }

    public CosmicEnvironment(){ // for now its empty
        this.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
        this.setBackground(Color.black);

    }

    public void mainFrame(){
        JFrame frame = new JFrame("Entity Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);

        CosmicEntityPanelEnv panel = new CosmicEntityPanelEnv();
        frame.add(panel);
        frame.setVisible(true);

      while (true) {
           panel.repaint(); // Redraw the panel

            // Move the entity
           panel.updateEntityPosition();

           try {
               Thread.sleep(10); // Pause for 50 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

    }


    public void runSimulation() {
        double[] arr= solver.getCurrentPosition(solver.env.Earth,14*24*60*60);
        //ArrayList<double[]> otherPlanets = new ArrayList<>();
        for (int i = 0; i < 26; i++) {
            solver.getCurrentPosition(solver.env.Earth,14*24*60*60);
            for (Planet planets : solver.collection) {
                    planets.getPosition();
                    mainFrame();
                }
            }    
        }    
    }



}