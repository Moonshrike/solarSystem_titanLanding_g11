package Controllers;

import SpaceObjects.CollisionBody;

public class SigmaOpenloopController implements Controller{
    private CollisionBody spaceship;
    public SigmaOpenloopController(CollisionBody spaceship){
        this.spaceship = spaceship;
    }

    public double[] distanceToSurface(){
        return null;
    }

    public double computeTrajectory(){
        return 0;
    }

    public void update(){

    }
    @Override
    public boolean isLanded(CollisionBody titan, CollisionBody spaceship) {
        return false;
    }

    @Override
    public boolean isLandedSafely() {
        return false;
    }
}
