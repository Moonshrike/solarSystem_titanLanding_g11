
//public class dataStoring {
//   public static Planet Sun = new Planet(new double[]{0,0,0},new double[] {0,0,0},1.99E+30,696340);
//   public static Planet Mercury = new Planet(new double[]{7.83E+06,4.49E+07,2.87E+06},new double[] {-5.75E+01, 1.15E+01, 6.22E+00},13.30E+23,2440);
//   public static Planet Venus = new Planet(new double[]{-2.82E+07,1.04E+08,3.01E+06},new double[] {-3.40E+01, -8.97E+00, 1.84E+00},4.87E+24,6052);
//   public static Planet Earth = new Planet(new double[]{-1.48E+08,-2.78E+07,3.37E+04},new double[] {5.05E+00, -2.94E+01, 1.71E-03},5.97E+24,6371);
//   public static Planet Moon = new Planet(new double[]{-1.48E+08,-2.75E+07,7.02E+04},new double[] {4.34E+00, -3.00E+01, -1.16E-02},7.35E+22,1737);
//   public static Planet Mars = new Planet(new double[]{-1.59E+08, 1.89E+08, 7.87E+06 },new double[] {-1.77E+01, -1.35E+01, 1.52E-01},6.42E+23,3390);
//   public static Planet Jupiter = new Planet(new double[]{6.93E+08, 2.59E+08, -1.66E+07 },new double[] {-4.71E+00, 1.29E+01, 5.22E-02},1.90E+27,69911);
//   public static Planet Saturn = new Planet(new double[]{1.25E+09, -7.60E+08, -3.67E+07 },new double[] {4.47E+00, 8.24E+00, -3.21E-01},5.68E+26,58232);
//   public static Planet Titan = new Planet(new double[]{1.25E+09, -7.61E+08, -3.63E+07},new double[] {9.00E+00, 1.11E+01, -2.25E+00},1.35E+23,2575);
//   public static Planet Neptune = new Planet(new double[]{4.45E+09, -3.98E+08, -9.45E+07},new double[] {4.48E-01, 5.45E+00, -1.23E-01},1.02E+26,24622);
//   public static Planet urAnus = new Planet(new double[]{1.96E+09, 2.19E+09, -1.72E+07 },new double[] {-5.13E+00, 4.22E+00, 8.21E-02},8.68E+25,25362);
//   public static Planet missile = new Planet(new double[]{-1.48E+08,-2.78E+07,3.37E+04},new double[] {5.05E+00, -2.94E+01, 1.71E-03},50000, 0);
//
//   public static Planet[] getAllPlanets() {
//      Planet[] planets = {Sun, Mercury, Venus, Earth, Moon, Mars, Jupiter, Saturn, Titan, Neptune, urAnus};
//      for (Planet planet : planets) {
//         System.out.println(getName(planet) + ": " + planet.getRadius());
//     }
//      return planets;
//   }
//
//
//   public static String getName(Planet planet) {
//      if (planet == Sun) {
//         return "Sun";
//      } else if (planet == Mercury) {
//         return "Mercury";
//      } else if (planet == Venus) {
//         return "Venus";
//      } else if (planet == Earth) {
//         return "Earth";
//      } else if (planet == Moon) {
//         return "Moon";
//      } else if (planet == Mars) {
//         return "Mars";
//      } else if (planet == Jupiter) {
//         return "Jupiter";
//      } else if (planet == Saturn) {
//         return "Saturn";
//      } else if (planet == Titan) {
//         return "Titan";
//      } else if (planet == Neptune) {
//         return "Neptune";
//      } else if (planet == urAnus) {
//         return "Uranus";
//      }
//
//      else {
//         return "Unknown planet";
//      }
//   }
//   public static void main(String[] args) {
//      System.out.println(getAllPlanets());
//   }
//}
