//package Physics;
//
//import Main.CosmicEntityPanelEnv;
//
//import javax.swing.*;
//import java.awt.*;
//
//public class FindVelocityLauncher extends JPanel { // the game will be implemented here
//    final static int FRAME_WIDTH = 1200;
//    final static int FRAME_HEIGHT = 800;
//
//    public static void main(String[] args) {
//
//        FindVelocityLauncher game = new FindVelocityLauncher();
//        game.mainFrame();
//    }
//
//    public FindVelocityLauncher() { // for now its empty
//        this.setPreferredSize(new Dimension(FRAME_WIDTH, FRAME_HEIGHT));
//        this.setBackground(Color.black);
//    }
//
//    public void mainFrame() {
//        JFrame frame = new JFrame("Entity Example");
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
//
//        CosmicEntityPanelEnv panel = new CosmicEntityPanelEnv();
//        frame.add(panel);
//        frame.setVisible(true);
//
//        panel.timeStep = 6000;
//        gameLoopVelocityFinding(panel);
//    }
//
//    public void gameLoopVelocityFinding(CosmicEntityPanelEnv panel) {
//
//        double[] velocity = { 41, 39, 0 };
//        double[] bestVelocity = {41, 39, 0};
//        double bestDistance = 90e9;
//        double step = 1;
//
//        int percent = 0;
//
//        for (double x = -10; x < 10; x=x+step) {
//            //System.out.println("loaded: "+percent+" %");
//            for (double y = -5; y < 5; y=y+step) {
//                for (double z = -10; z < 10; z=z+step) {
//
//                    panel.init(new double[] { velocity[0] + x, velocity[1] + y, velocity[2] + z });
//
//                    int index = 0;
//                    while ( index < 366 * 24 * 100 && !panel.closestDistanceReached) {
//
//                        panel.repaint(); // Redraw the panel
//
//                        // Move the entity
//                        panel.updateEntityPosition();
//
//                        if (index % (31 * 24) == 0) {
//
//                            panel.getClosestDistance();
//                        }
//
//                        try {
//                            Thread.sleep(0); // Pause for 50 milliseconds
//                        } catch (InterruptedException e) {
//                            e.printStackTrace();
//                        }
//                        index++;
//                    }
//
//                    if(panel.closestDistance < bestDistance) {
//
//                        bestDistance = panel.closestDistance;
//                        System.out.println("new best distance found: "+bestDistance);
//                        System.out.println("x: " + x + " y: " + y + " z: " + z);
//                        bestVelocity = new double[] {velocity[0] + x, velocity[1] + y, velocity[2] + z};
//                        System.out.println("velocity x: "+(velocity[0] + x)+" y: "+ (velocity[1] + y)+" z: "+ (velocity[2] + z));
//
//                    }
//                }
//            }
//            percent = percent + (5);
//        }
//        System.out.println("finished");
//    }
//}
