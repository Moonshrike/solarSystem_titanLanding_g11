package Controllers;

import Main.CosmicEntityPanelEnv;
import Main.CosmicEnvironment;
import Main.GetData;
import Main.LandingPhase;
import Physics.PhysicsState;
import Solvers.EulerSolvers;
import SpaceObjects.CollisionBody;
import SpaceObjects.LandingModule;
import SpaceObjects.Spaceship;

public class FeedbackController{
    private static final double g = 1.352e-3;
    private final double uMax=10*g;
    private final double vMax= 1;
    private double theta=0;

    private  final double DELTA_X = 0.0001; // Tolerance for x position
    private  final double DELTA_THETA = 0.02; // Tolerance for theta angle
    private  final double EPSILON_X = 0.0001; // Tolerance for x velocity
    private  final double EPSILON_Y = 0.0001; // Tolerance for y velocity
    private  final double EPSILON_THETA = 0.01; // Tolerance for angular velocity
    public double[] z;
    public double[] dz;

    public double timeStep=1;

//    public static void main(String[] args) {
//        new CosmicEntityPanelEnv();
//        FeedbackController controller = new FeedbackController((CollisionBody) CosmicEntityPanelEnv.planetsList.get(11));
//
//        // do for loop that updates every 1 minute or so
//        // check position of ship in relation to where it has to land
//        // check velocity of ship
//        // finish this loop
//
//
//        for(int i=0; i<24*60*60; i++){
//            System.out.println(CosmicEntityPanelEnv.planetsList.get(11).getPosition()[0]);
//            controller.updateSpaceshipLanding();
//        }
//
//
//    }

    private static CollisionBody spaceship;
    private static CollisionBody titan;

    public FeedbackController(CollisionBody spaceship, CollisionBody titan){
       // System.out.println(spaceship.getPosition()[0]+" "+spaceship.getVelocity()[0]);
        this.spaceship= spaceship;
        this.titan=titan;
        z= new double[]{spaceship.getPosition()[0], spaceship.getVelocity()[0], spaceship.getPosition()[1], spaceship.getVelocity()[1], getInitialTheta(), getInitialThetaDer()};
        dz= new double[]{spaceship.getVelocity()[0],spaceship.getAcceleration()[0],spaceship.getVelocity()[0],spaceship.getAcceleration()[1],getInitialThetaDer(),0};
    }

    public double findTheta(double accX,double accY){

        double theta = Math.atan2(accY, accX);
        return theta;
    }


    /**
     * Euler solver needs to be changed
     */
    public void updateSpaceshipLanding(){


        double currentTheta = findTheta(PhysicsState.getAccelerationVector(spaceship, CosmicEntityPanelEnv.planetsList)[0],PhysicsState.getAccelerationVector(spaceship, CosmicEntityPanelEnv.planetsList)[1]-g);


        double v=findV(timeStep,currentTheta,z[4],dz[4]);
        dz[4] = z[5];

        if(v>vMax){
            v=vMax;
        }
        dz[5]=v; // v value

        dz[4]= dz[4]+timeStep*dz[5]; // thetaDer value


        z[4]=z[4]+timeStep*dz[4]; //theta value

       setTheta(z[4]);



        double u;
        if (Math.abs(spaceship.getPosition()[0]-titan.getPosition()[0])<1){
            u= findU(PhysicsState.getAccelerationVector(spaceship, CosmicEntityPanelEnv.planetsList)[0],Math.sin(this.theta));
        }else {
            u= findU(PhysicsState.getAccelerationVector(spaceship, CosmicEntityPanelEnv.planetsList)[1],Math.cos(this.theta)-g);
        }

        if(u>uMax){
            u=uMax;
        }

        double accX=u*Math.sin(theta);
        double accY=u*Math.cos(theta)-g;


        double[] acceleration = spaceship.getAcceleration();

        //spaceship.setAcceleration(new double[]{spaceship.getAcceleration()[0],spaceship.getAcceleration()[1],getTheta()});

        //double[] acceleration=spaceship.getAcceleration();

        double[] newPosition = EulerSolvers.ImprovedEulersStep(spaceship.getPosition(),
                spaceship.getVelocity(), EulerSolvers.EulersStep(spaceship.getVelocity(), acceleration, timeStep),
                timeStep);

        spaceship.setPosition(newPosition);

        double[] newAcceleration = {accX,accY}; // we compute the acceleration here
        spaceship.setAcceleration(newAcceleration);

        // Calculate the new velocity
        double[] newVelocity = EulerSolvers.ImprovedEulersStep(spaceship.getVelocity(), acceleration, newAcceleration, timeStep);
        spaceship.setVelocity(newVelocity);
       // System.out.println(Math.abs(spaceship.getPosition()[0]-CosmicEntityPanelEnv.planetsList.get(8).getPosition()[0])+"x");
    }

    public double findV(double timeStep, double currentTheta, double prevTheta, double prevprevThetaDer){
        double v= (1/(timeStep))*((currentTheta-prevTheta)/timeStep - prevprevThetaDer);
        return v;
    }


    public double[] getInitialPosition(){
        return spaceship.getPosition();
    }

    public static double[] getInitialVelocity(){
        double v0x=Math.sqrt(10*Math.abs(CosmicEntityPanelEnv.spaceship.getPosition()[0])*g);
        double v0y=0;
        double[] initialVel={v0x,v0y};
        return initialVel;
    }
    public double getInitialTheta(){
        return 0;
    }

    public double getInitialThetaDer(){
        return 0;
    }

    //
//    public double initialVelAndTheta(){
//        double[] distance=new double[2];
//        for (int i = 0; i < 2; i++) {
//            distance[i] = CosmicEntityPanelEnv.planetsList.get(8).getPosition()[i] - spaceship.getPosition()[i];
//        }
//        spaceship.setVelocity(spaceship.getDesiredVelocity(distance,24*3600));
//        return 0;
//    }




//    public double[] calculateMainThrusterAcceleration() {
//        double[] mainThrusterAcceleration = new double[2];
//
//        // calculating u, to get the formula from the manual
//        double u = calculateU();
//
//        double accelerationX = u * Math.sin(theta);
//        double accelerationY = u * Math.cos(theta) - GRAVITY;
//
//        mainThrusterAcceleration[0] = accelerationX;
//        mainThrusterAcceleration[1] = accelerationY;
//
//        this.mainThrusterAcceleration = mainThrusterAcceleration;
//
//        return mainThrusterAcceleration;
//    }
    public void setTheta(double theta){
        this.theta=theta;
    }

    public double getTheta(){
        return this.theta;
    }
    /**
     *
     * @return
     */

    /**
     *
     * @return
     */
    public double findU(double accelerationX, double cosTheta){

        return accelerationX/cosTheta;
    }

//    public static void update(double timeStep) {
//
//
//        // in this loop the velocity and position of the planet is calculated for
//        // each time step
//        ArrayList<CollisionBody> newPos = null;
//
//
//        newPos = (ArrayList<CollisionBody>) CosmicEntityPanelEnv.planetsList.clone();
//
//
//        for (int j = 0; j < CosmicEntityPanelEnv.planetsList.size(); j++) {
//            // Calculate new positions for each planet
//            CollisionBody planets = CosmicEntityPanelEnv.planetsList.get(j);
//            CollisionBody planetscopy = newPos.get(j);
//
//            double[] acceleration = planetscopy.getAcceleration();
//
//            double[] newPosition = ImprovedEulersStep(planetscopy.getPosition(),
//                    planetscopy.getVelocity(), EulersStep(planetscopy.getVelocity(), acceleration, timeStep),
//                    timeStep);
//
//            planetscopy.setPosition(newPosition);
//
//            double[] newAcceleration = PhysicsState.getAccelerationVector(planetscopy); // we compute the acceleration here
//            planetscopy.setAcceleration(newAcceleration);
//
//            // Calculate the new velocity
//            double[] newVelocity = ImprovedEulersStep(planetscopy.getVelocity(), acceleration, newAcceleration, timeStep);
//
////            if (planetscopy instanceof Spaceship && ((CosmicEnvironment.getTime() == 151)|| (CosmicEnvironment.getDay() >= 200 && CosmicEnvironment.getDay() < 340))) {
////
////                newVelocity = (SpacetripProcess.thrustToTitan((Spaceship) planetscopy, CosmicEnvironment.getDay()));
////
////            }
////            else if(planetscopy instanceof Spaceship && ((CosmicEnvironment.getDay() == 350)|| (CosmicEnvironment.getDay() == 540) || (CosmicEnvironment.getDay() == 651)|| (CosmicEnvironment.getDay() >= 720 && CosmicEnvironment.getDay() < 730))){
////
////                newVelocity=(SpacetripProcess.thrustToReturn((Spaceship) planetscopy, CosmicEnvironment.getDay()));
////            }
//
//            planetscopy.setVelocity(newVelocity);
//
//        }
//
//        CosmicEntityPanelEnv.planetsList = (ArrayList<CollisionBody>) newPos.clone();
//
//    }


//    public static double[] equationSolver(double derX,double derY){
//        double[] thetaAndUArray=new double[2];
//        double[] solution = new double[2];
//
//        double theta = Math.atan2(derY, derX);
//
//
//        // Solve for u
//        double u = derY / Math.cos(theta);
//
//        solution[0] = u;
//        solution[1] = theta;
//
//        return solution;
//    }
}

