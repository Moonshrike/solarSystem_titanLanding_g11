//package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

//public class DataCollection {
//
//  private ArrayList<Planet> planets;
//  Planet Sun = new Planet(new double[]{0,0,0},new double[] {0,0,0},1.99e30,696340);
//  Planet Mercury = new Planet(new double[]{7.83e06,4.49e07,2.87e06},new double[] {-5.75e01, 1.15e01, 6.22e00},13.30e23,2440);
//  Planet Venus = new Planet(new double[]{-2.82e07,1.04e08,3.01e06},new double[] {-3.40e01, -8.97e00, 1.84e00},4.87e24,6052);
//  Planet Earth = new Planet(new double[]{-1.48e08,-2.78e07,3.37e04},new double[] {5.05e00, -2.94e01, 1.71e-03},5.97e24,6371);
//  Planet Moon = new Planet(new double[]{-1.48e08,-2.75e07,7.02e04},new double[] {4.34e00, -3.00e01, -1.16e-02},7.35e22,1737);
//  Planet Mars = new Planet(new double[]{-1.59e08, 1.89e08, 7.87e06 },new double[] {-1.77e01, -1.35e01, 1.52e-01},6.42e23,3390);
//  Planet Jupiter = new Planet(new double[]{6.93e08, 2.59e08, -1.66e07 },new double[] {-4.71e00, 1.29e01, 5.22e-02},1.90e27,69911);
//  Planet Saturn = new Planet(new double[]{1.25e09, -7.60e08, -3.67e07 },new double[] {4.47e00, 8.24e00, -3.21e-01},5.68e26,58232);
//  Planet Titan = new Planet(new double[]{1.25e09, -7.61e08, -3.63e07},new double[] {9.00e00, 1.11e01, -2.25e00},1.35e23,2575);
//  Planet Neptune = new Planet(new double[]{4.45e09, -3.98e08, -9.45e07},new double[] {4.48e-01, 5.45e00, -1.23e-01},1.02e26,24622);
//  Planet urAnus = new Planet(new double[]{1.96e09, 2.19e09, -1.72e07 },new double[] {-5.13e00, 4.22e00, 8.21e-02},8.68e25,25362);
//  Planet spaceship=new Planet(new double[]{-1.48E+08,-2.78E+07,3.37E+04},new double[] {34.64,34.64,34.64},50000,0.03);
//
//
//  public DataCollection(){
//    this.planets=new ArrayList<>();
//
//    planets.add(Sun);
//    planets.add(Mercury);
//    planets.add(Venus);
//    planets.add(Earth);
//    planets.add(Moon);
//    planets.add(Mars);
//    planets.add(Jupiter);
//    planets.add(Saturn);
//    planets.add(Titan);
//    planets.add(Neptune);
//    planets.add(urAnus);
//    planets.add(spaceship);
//   }
//   public ArrayList<Planet> getData(){
//    return planets;
//   }
//  public Object getName(Planet planet) {
//      if (planet == Sun) {
//        return "Sun";
//    } else if (planet == Mercury) {
//        return "Mercury";
//    } else if (planet == Venus) {
//        return "Venus";
//    } else if (planet == Earth) {
//        return "Earth";
//    } else if (planet == Moon) {
//        return "Moon";
//    } else if (planet == Mars) {
//        return "Mars";
//    } else if (planet == Jupiter) {
//        return "Jupiter";
//    } else if (planet == Saturn) {
//        return "Saturn";
//    } else if (planet == Titan) {
//        return "Titan";
//    } else if (planet == Neptune) {
//        return "Neptune";
//    } else if (planet == urAnus) {
//        return "Uranus";
//    }
//      else if (planet == spaceship){
//          return "Spaceship";
//      }
//     else {
//        return "Unknown planet";
//    }
//    }
//}
