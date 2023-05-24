package main.java.PrematureSUStem;

public class Pizdec {

    public static void main(String[] args) {
        double ptx = 6;
        double pty = 10;
        double ptz = 8;

        double psx = 3;
        double psy = 5;
        double psz = 4;

        double time = 30;

        double eDist = Pizdec.euclideanDist(ptx-psx, pty-psy, ptz-psz);
        double eVel = eDist/time;
        System.out.println(eVel);

        double vVel = 0;

        vVel = euclideanDist((ptx-psx)/time, (pty-psy)/time, (ptz-psz)/time);

        System.out.println(vVel);

    }

    public static double euclideanDist(double x, double y, double z){
        double result = Math.sqrt(Math.pow(x,2) + Math.pow(y, 2)+ Math.pow(z, 2));

        return result;
    }

}
