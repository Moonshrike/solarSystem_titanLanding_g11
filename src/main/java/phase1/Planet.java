public class Planet {
    private double[] position;
    private double[] velocity;
    private double mass;
    private double radius;


    public Planet(double[] position, double[] velocity, double mass, double radius ) {
        this.position = position;
        this.velocity = velocity;
        this.mass = mass;
        this.radius = radius;
    }

    public double[] getPosition() {
        return position;
    }

    public double[] getVelocity(){
        return velocity;
    }

    public double getMass() {
        return mass;
    }

    public double getRadius() {
        return radius;
    }

    public static void main(String[] args) {
        Planet Sun = new Planet(new double[]{0,0,0},new double[] {0,0,0},1.99E+30,696340);
        Planet Mercury = new Planet(new double[]{7.83E+06,4.49E+07,2.87E+06},new double[] {-5.75E+01, 1.15E+01, 6.22E+00},13.30E+23,2440);
        Planet Venus = new Planet(new double[]{-2.82E+07,1.04E+08,3.01E+06},new double[] {-3.40E+01, -8.97E+00, 1.84E+00},4.87E+24,6052);
        Planet Earth = new Planet(new double[]{-1.48E+08,-2.78E+07,3.37E+04},new double[] {5.05E+00, -2.94E+01, 1.71E-03},5.97E+24,6371);
        Planet Moon = new Planet(new double[]{-1.48E+08,-2.75E+07,7.02E+04},new double[] {4.34E+00, -3.00E+01, -1.16E-02},7.35E+22,1737);
        Planet Mars = new Planet(new double[]{-1.59E+08, 1.89E+08, 7.87E+06 },new double[] {-1.77E+01, -1.35E+01, 1.52E-01},6.42E+23,3390);
        Planet Jupiter = new Planet(new double[]{6.93E+08, 2.59E+08, -1.66E+07 },new double[] {-4.71E+00, 1.29E+01, 5.22E-02},1.90E+27,69911);
        Planet Saturn = new Planet(new double[]{1.25E+09, -7.60E+08, -3.67E+07 },new double[] {4.47E+00, 8.24E+00, -3.21E-01},5.68E+26,58232);
        Planet Titan = new Planet(new double[]{1.25E+09, -7.61E+08, -3.63E+07},new double[] {9.00E+00, 1.11E+01, -2.25E+00},1.35E+23,2575);
        Planet Neptune = new Planet(new double[]{4.45E+09, -3.98E+08, -9.45E+07},new double[] {4.48E-01, 5.45E+00, -1.23E-01},1.02E+26,24622);
        Planet urAnus = new Planet(new double[]{1.96E+09, 2.19E+09, -1.72E+07 },new double[] {-5.13E+00, 4.22E+00, 8.21E-02},8.68E+25,25362);
    }
}
