package main.java;

public interface ThrustMeBaby {

   public static double getThrustForce(){
    //this thrust force is variable, we can change this
    return 30000000;
   }

   public static double fuelConsumed(double stepSize){
    return (stepSize * getThrustForce());
    //units are different
    //this is what we need to optimize 
    //optimize calling this method
   }

   public static double distTravelled(){
    return 0;
   }

   public static double getImpulse(double stepSize){
    double imp = (stepSize)*getThrustForce();
    return imp;
   }

   public static double getVelImp(double stepSize, double mass){
    double vel = (getImpulse(stepSize))/mass;

    return vel;
    //add this velocity to velocity calcuated from Euler or other solvers
   }

   




}