package main.java;

import java.awt.Image;
import java.io.*;
import java.io.ObjectInputStream.GetField;
import java.util.ArrayList;
import java.util.Arrays;

import javax.imageio.ImageIO;

public class PlanetFactory {

    public enum PlanetName {
        SUN, MERCURY, VENUS, EARTH, MOON, MARS, JUPITER, SATURN, TITAN, NEPTUNE, URANUS, SPACESHIP
    }

    public Planet getPlanet(PlanetName planetName) {

        Planet planet = null;

        try {

            FileReader fr = new FileReader("src/main/java/data.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {

                if (line.toUpperCase().indexOf(planetName.toString()) != -1) {
                    planet = createPlanet(line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return planet;

    }

    public ArrayList<CollisionBody> getPlanetList() {

        ArrayList<CollisionBody> planets = new ArrayList<>();

        try {

            FileReader fr = new FileReader("src/main/java/data.txt");
            BufferedReader br = new BufferedReader(fr);
            String line;

            while ((line = br.readLine()) != null) {

                if (line.indexOf("name") == -1) { // don't read the first line
                    Planet planet = createPlanet(line);
                    planets.add(planet);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return planets;

    }

    private Planet createPlanet(String line) throws IOException {
        Planet planet;
        String[] tempSplit = line.split("\\|");
//        System.out.println("loading : " + line);
        String name = tempSplit[0];
        double[] position = { Double.valueOf(tempSplit[1]), Double.valueOf(tempSplit[2]),
                Double.valueOf(tempSplit[3]) };
        double[] velocity = { Double.valueOf(tempSplit[4]), Double.valueOf(tempSplit[5]),
                Double.valueOf(tempSplit[6]) };
        double mass = Double.valueOf(tempSplit[7]);
        double radius = Double.valueOf(tempSplit[8]);
        Image image = ImageIO.read(new File(tempSplit[9]));
        ;
        planet = new Planet(position, velocity, mass, radius, name, image);
        return planet;
    }

    public static void main(String[] args) throws IOException {

        PlanetFactory planetFactory = new PlanetFactory();
        Planet moon = planetFactory.getPlanet(PlanetFactory.PlanetName.MOON);
    }
}