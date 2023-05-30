
import java.awt.*;
import java.awt.geom.Ellipse2D;

public class Spaceship implements CollisionBody {

    private double mass = 50000;
    private double radius;
    private String name = "Spaceship";
    private Image image;
    private double[] position;
    private double[] velocity;
    private final double thrust=30000000;
    private double fuelConsumed=0;
    public Spaceship(double[] position, double[] velocity, double mass, double radius, String name, Image image){
        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.radius = radius;
        this.name=name;
        this.image = image;
    }
    public double[] getPosition(){
        return this.position;
    }
    public double[] getVelocity(){
        return this.velocity;
    }

    @Override
    public void setVelocity(double[] vel) {
        this.velocity = vel;
    }

    @Override
    public void setPosition(double[] pos) {
        this.position = pos;
    }

    public double getMass(){
        return mass;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getRadius() {
        return 0;
    }

    public double getFuelConsumed(){
        return  this.fuelConsumed;
    }

    public void setFuelConsumption(double addFuelConsumption){
        this.fuelConsumed+=addFuelConsumption;
    }


    /**
     * @see CollisionBody
     * */
    public boolean collide() {
        return false;
    }

    /**
     * @see CollisionBody
     * */
    @Override
    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        Shape shape = new Ellipse2D.Double(position[0], position[1], radius * 2, radius * 2);

        if (image != null) {
            int imgWidth = (int) (this.radius * 2);
            int imgHeight = (int) (this.radius * 2);
            double imgX = this.position[0] / 3000000;
            double imgY = this.position[1] / 3000000;

            g.drawImage(image, (int) ( imgX + CosmicEnvironment.FRAME_WIDTH / 2 - this.radius), (int) (imgY + CosmicEnvironment.FRAME_HEIGHT / 2 - this.radius), imgHeight, imgWidth, null);
        }
    }

    /**
     * The method gets a direct velocity vector to the Planet, that is specified in SpacetripProcess class.
     * @param distance - distance between two objects
     * @param time - time difference between current time and the time of the arrival.
     * */
    public double[] getDesiredVelocity(double[] distance, double time){

        double[] desVel = new double[3];

        for (int i = 0; i < desVel.length; i++) {
            desVel[i] = distance[i]/(time*60*60*24);
        }

        return desVel;
    }

    /**
     * The method for applying thrust, using impulse formula
     * @param desVel - desired velocity to be reached by impulse
     * */
    public double[] impulseApplier(double[] desVel){
        double[] impulse = new double[3];
        double[] updatedVel = new double[3];

        for (int i = 0; i < impulse.length; i++) {
            impulse[i] = this.getMass() * (desVel[i] - this.getVelocity()[i]);
        }

        double impulseNorm = PhysicsState.euclideanDist(impulse[0], impulse[1], impulse[2]);

        if (impulseNorm <= thrust*60){
            for (int i = 0; i < impulse.length; i++) {
                updatedVel[i] = this.getVelocity()[i] + impulse[i]/this.getMass();
            }
            this.fuelConsumed+=impulseNorm*0.001*60;
        } else { // do the magnitude thing
            for (int i = 0; i < impulse.length; i++) {
                updatedVel[i] = this.getVelocity()[i] + ((impulse[i]/impulseNorm)*thrust)/this.getMass();
            }
            this.fuelConsumed+=thrust*0.001*60;
        }
        return updatedVel;
    }
}
