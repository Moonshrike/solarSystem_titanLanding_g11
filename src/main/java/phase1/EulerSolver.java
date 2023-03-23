package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;


public class EulerSolver {
    CosmicEntityPanelEnv env=new CosmicEntityPanelEnv();
    ArrayList<Planet> collection=env.planetsList;

    public double[] getGravitationalForce(Planet planet){
        double[] gravitionVector=new double[3];
        final double G=6.6743 * Math.pow(10, -20);
        for (int i = 0; i < 3; i++) {
            for (Planet otherPlanets : collection){
                if(otherPlanets.getPosition()[i]-planet.getPosition()[i]!=0 && (int)otherPlanets.getMass()!=50000 && !planet.getName().equals("Sun")){
                    gravitionVector[i]+=(G*otherPlanets.getMass()*planet.getMass())*((planet.getPosition()[i]-otherPlanets.getPosition()[i])/Math.pow(Math.sqrt(Math.pow(planet.getPosition()[i]-otherPlanets.getPosition()[i],2)),3));
                }
            }
        }
        for (int i = 0; i < gravitionVector.length; i++) {
            gravitionVector[i]=-gravitionVector[i];
        }
        return gravitionVector;//we obtain a 3d vector
    }

    public double[] getAccelerationVector(Planet planet){
        double[] array=getGravitationalForce(planet);
        double mass=planet.getMass();
        double[] accelerationVector=new double[3];
        for(int i=0;i<array.length;i++){
            accelerationVector[i]=array[i]/mass;
        }
        return accelerationVector;//we obtain a 3d vector
    }
    public void eulerMethod(int nrSteps, double timeStep) {

        for (int i = 0; i < nrSteps; i++) {   // in this loop the velocity and position of the planet is calculated for each time step
            // Calculate new positions for each planet
            for (int j = 0; j < collection.size(); j++) {
                Planet planet = collection.get(j);
                double[] acceleration =getAccelerationVector(planet); //we need the acceleration here

                // Calculate the new velocity
                double[] newVelocity = new double[3];
                for (int k = 0; k < 3; k++) {
                    newVelocity[k] = planet.getVelocity()[k] + acceleration[k] * timeStep;
                }
                planet.setVelocity(newVelocity);

                // Calculate the new position
                double[] newPosition = new double[3];
                for (int g = 0; g < 3; g++) {
                    newPosition[g] = planet.getPosition()[g] + planet.getVelocity()[g] * timeStep;
                }
                planet.setPosition(newPosition);

                // Print new position for planets
               // System.out.printf("Planet %s position: (%.2f, %.2f, %.2f)\n", planet.getName(), newPosition[0] , newPosition[1], newPosition[2]);
            }
        }
    }
    // public double[] getPosition(Planet planet,double timeStep){
    //     double[] arr=new double[3];
    //     for (Planet planets : collection) {
    //         if(planet.getName().equals(planets.getName())){
    //             eulerMethod(1, timeStep);
    //             arr=planets.getPosition();
    //         }
    //     }
    //     return arr;
    // }

    public static void main(String[] args) {
        EulerSolver helper=new EulerSolver();
        double[] initPosition=helper.env.Earth.getPosition();
        for(double d : initPosition){
            System.out.println(d);
        }
        double timeStep = 14*24*60*60;
        double totalTime =365*24*60*60;
        int nrStep = (int)(totalTime/timeStep);

        helper.eulerMethod(nrStep,timeStep);
        double[] newPosition=helper.env.Earth.getPosition();
        for(double d : newPosition) {
            System.out.println(d);
        }
    }

    /**
     * The class CosmicEntityPanelEnv is created to store celestial objects and manipulate them
     */
    public static class CosmicEntityPanelEnv extends JPanel {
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
         Planet urAnus;
        Planet spaceship;
        static ArrayList<Planet> planetsList;

        /////////////////
        Image imgSun ;
        Image imgMercury;
        Image imgVenus;
        Image imgEarth;
        Image imgMoon;
        Image imgMars;
        Image imgJupiter;
        Image imgSaturn;
        Image imgTitan;
        Image imgNeptune;
        Image imgurAnus;
        Image imgSpaceShip;

        //EulerSolver pos;

        public CosmicEntityPanelEnv() {
            //this.pos = new EulerSolver();

            try {
                 imgSun = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1.png"));
                 imgMercury = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Mercury.png"));
                 imgVenus = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Venus.png"));
                 imgEarth = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/earth.png"));
                 imgMoon = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Moon.png"));
                 imgMars = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Mars.png"));
                 imgJupiter = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Jupiter.png"));
                 imgSaturn = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Saturn.png"));
                 imgTitan = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Titan.png"));
                 imgNeptune = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Neptune.png"));
                 imgurAnus = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Uranus.png"));
                 imgSpaceShip = ImageIO.read(new File("GitHub/solarSystem_titanLanding_g11/src/main/resources/phase1/Banana.png"));


            } catch (IOException e) {
                e.printStackTrace();
            }
             Sun = new Planet(new double[]{0,0,0},new double[] {0,0,0},1.99e30,50,"Sun",imgSun);
             Mercury = new Planet(new double[]{7.83e06,4.49e07,2.87e06},new double[] {-5.75e01, 1.15e01, 6.22e00},3.30E+23,10,"Mercury",imgMercury);
             Venus = new Planet(new double[]{-2.82e07,1.04e08,3.01e06},new double[] {-3.40e01, -8.97e00, 1.84e00},4.87E+24,10,"Venus",imgVenus);
             Earth = new Planet(new double[]{-1.48e08,-2.78e07,3.37e04},new double[] {5.05e00, -2.94e01, 1.71e-03}, 5.97E+24, 10,"Earth",imgEarth);
             Moon = new Planet(new double[]{-1.48e08,-2.75e07,7.02e04},new double[] {4.34e00, -3.00e01, -1.16e-02},7.35E+22,10,"Moon",imgMoon);
             Mars = new Planet(new double[]{-1.59e08, 1.89e08, 7.87e06 },new double[] {-1.77e01, -1.35e01, 1.52e-01},6.42E+23,10,"Mars",imgMars);
             Jupiter = new Planet(new double[]{6.93e08, 2.59e08, -1.66e07 },new double[] {-4.71e00, 1.29e01, 5.22e-02},1.90E+27,20,"Jupiter",imgJupiter);
             Saturn = new Planet(new double[]{1.25e09, -7.60e08, -3.67e07 },new double[] {4.47e00, 8.24e00, -3.21e-01},5.68E+26,20,"Saturn",imgSaturn);
             Titan = new Planet(new double[]{1.25e09, -7.61e08, -3.63e07},new double[] {9.00e00, 1.11e01, -2.25e00},1.35E+23,5,"Titan",imgTitan);
             Neptune = new Planet(new double[]{4.45e09, -3.98e08, -9.45e07},new double[] {4.48e-01, 5.45e00, -1.23e-01},1.02E+26,20,"Neptune",imgNeptune);
             urAnus = new Planet(new double[]{1.96e09, 2.19e09, -1.72e07 },new double[] {-5.13e00, 4.22e00, 8.21e-02},8.68E+25,20,"Uranus",imgurAnus);
             spaceship= new Planet(new double[]{-1.48E+08,-2.78E+07,3.37E+04 },new double[] {34.64,34.64,34.64},8.68e25,5,"Spaceship",imgSpaceShip);

             planetsList=new ArrayList<>();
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
             planetsList.add(urAnus);
             planetsList.add(spaceship);
        }

        public double[] getGravitationalForce(Planet planet){
            double[] gravitionVector=new double[3];
            final double G=6.6743 * Math.pow(10, -20);
            for (int i = 0; i < 3; i++) {
                for (Planet otherPlanets : planetsList){
                    if(otherPlanets.getPosition()[i]-planet.getPosition()[i]!=0 && !otherPlanets.getName().equals("Spaceship") && !planet.getName().equals("Sun")){ //!otherPlanets.getName().equals(planet.getName()) && !otherPlanets.getName().equals("Spaceship") && !planet.getName().equals("Sun")
                        double euclideanDist=Math.pow(planet.getPosition()[0]-otherPlanets.getPosition()[0],2)+Math.pow(planet.getPosition()[1]-otherPlanets.getPosition()[1],2)+Math.pow(planet.getPosition()[2]-otherPlanets.getPosition()[2],2);
                        gravitionVector[i] += (G*otherPlanets.getMass()*planet.getMass()) * ((planet.getPosition()[i] - otherPlanets.getPosition()[i]) / Math.pow(Math.sqrt(euclideanDist),3));
                    }
                }
            }
            for (int i = 0; i < gravitionVector.length; i++) {
                gravitionVector[i]=-gravitionVector[i];
            }
            return gravitionVector;//we obtain a 3d vector
        }

        public double[] getAccelerationVector(Planet planet){
            double[] array=getGravitationalForce(planet);
            double mass=planet.getMass();
            double[] accelerationVector=new double[3];
            for(int i=0;i<array.length;i++){
                accelerationVector[i]=array[i]/mass;
            }
            return accelerationVector;//we obtain a 3d vector
        }
        public double[] getVelocityVector(Planet planet,double timeStep){
            double[] acceleration=getAccelerationVector(planet);
            double[] newVelocity=new double[3];
            for (int i= 0; i < 3; i++) {
                newVelocity[i]=planet.getVelocity()[i]+acceleration[i]*timeStep;
            }

            return newVelocity;
        }

        public double[] getPositionVector(Planet planet,double timeStep){
            double[] velocity=getVelocityVector(planet, timeStep);
            double[] newPosition=new double[3];
            for (int i = 0; i < 3; i++) {
                newPosition[i]= planet.getPosition()[i] + planet.getVelocity()[i] * timeStep;
            }
            return newPosition;
        }

        public void eulerMethod(int nrSteps, double timeStep) {

            for (int i = 0; i < nrSteps; i++) {   // in this loop the velocity and position of the planet is calculated for each time step
                // Calculate new positions for each planet

                for (int j = 0; j < planetsList.size(); j++) {

                    Planet planets = planetsList.get(j);
                    double[] acceleration = getAccelerationVector(planets); //we need the acceleration here

                    // Calculate the new velocity
                    double[] newVelocity = new double[3];
                    for (int k = 0; k < 3; k++) {
                        newVelocity[k] = planets.getVelocity()[k] + acceleration[k] * timeStep;
                    }
                    planets.setVelocity(newVelocity);

                    // Calculate the new position
                    double[] newPosition = new double[3];
                    for (int g = 0; g < 3; g++) {
                        newPosition[g] = planets.getPosition()[g] + planets.getVelocity()[g] * timeStep;
                    }

                    planets.setPosition(newPosition);
    //                planets.move(newVelocity[0], newVelocity[1], timeStep);

                    // Print new position for planets
                    System.out.println(31%i);
                    if (31%i == 0){
                        System.out.printf("Planet %s position: (%.2f)\n", planets.getName(), newPosition[0]);
                    }
//                    System.out.printf("Planet %s position: (%.2f, %.2f, %.2f)\n", planets.getName(), newPosition[0], newPosition[1], newPosition[2]);
                }
            }
        }

        public double[] getCurrentPosition(Planet planet,double timeStep){ //small change
            double[] arr=new double[3];
            eulerMethod(1, timeStep);
            arr=planet.getPosition();
            return arr;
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
            urAnus.draw(g);
            Titan.draw(g);
            Saturn.draw(g);
            Neptune.draw(g);
            spaceship.draw(g);
        }

        public void updateEntityPosition(){

            eulerMethod(1,5000);

    //            double[] positionArr=getPositionVector(planets, 14*24*60*60);
    //            planets.getPosition()[0]=positionArr[0];
    //            planets.getPosition()[1]=positionArr[1];



        }
    }
}