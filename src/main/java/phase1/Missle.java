
import GitHub.solarSystem_titanLanding_g11.src.main.java.phase1.EulerSolver;

import javax.swing.*;
import java.awt.*;



public class Missle { // object to come close to Titan
    private double mass;
    private double velocity;
    private double x;
    private double y;

    public  Missle(double mass, double velocity, double x, double y) {
        this.mass  = mass;
        this.velocity = velocity;
        this.x = x;
        this.y = y; 
    }

    
    public static void main(String[] args) {

    }

    public static class CosmicEnvironment extends JPanel { // the game will be implemented here
        final static int FRAME_WIDTH = 1200;
        final static int FRAME_HEIGHT = 800;
       // private EulerSolver solver = new EulerSolver();

        //    private CosmicEntity Sun = new CosmicEntity(0, 0, 100, 100, "src/GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1.png");
        public static void main(String[] args) {

            CosmicEnvironment game = new CosmicEnvironment();
            game.mainFrame();
            //game.runSimulation();

        }

        public CosmicEnvironment(){ // for now its empty
            this.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
            this.setBackground(Color.black);

        }

        public void mainFrame(){
            JFrame frame = new JFrame("Entity Example");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);

            EulerSolver.CosmicEntityPanelEnv panel = new EulerSolver.CosmicEntityPanelEnv();
            frame.add(panel);
            frame.setVisible(true);

          for (int index = 0; index < 10000; index++) {

              panel.repaint(); // Redraw the panel

             // Move the entity
              panel.updateEntityPosition();

              try {
                  Thread.sleep(1); // Pause for 50 milliseconds
              } catch (InterruptedException e) {
                  e.printStackTrace();
              }
          }


        }


        public void runSimulation() {

            for (int index = 0; index < 26; index++) {
            //   double[] arr= solver.getPosition(solver.env.Earth,14*24*60*60);
            //   double[] merArr = solver.env.Mercury.getPosition();
            //   double[] venArr = solver.env.Venus.getPosition();
            //   double[] marArr = solver.env.Mars.getPosition();
            //   double[] mooArr = solver.env.Moon.getPosition();
            //   double[] jupArr = solver.env.Jupiter.getPosition();
            //   double[] satArr = solver.env.Saturn.getPosition();
            //   double[] titArr = solver.env.Titan.getPosition();
            //   double[] nepArr = solver.env.Neptune.getPosition();
            //   double[] urAnusArr = solver.env.urAnus.getPosition();

            }
        }



    }
}
