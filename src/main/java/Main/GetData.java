package Main;

import SpaceObjects.CollisionBody;
import SpaceObjects.Planet;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;


/**
 * The Main.GetData class provides methods to retrieve data about planets and spaceship from a text file.
 */
public class GetData {


    /**
     * Enumeration representing the names of different planets and the spaceship
     */
    public enum PlanetName {
        SUN, MERCURY, VENUS, EARTH, MOON, MARS, JUPITER, SATURN, TITAN, NEPTUNE, URANUS, SPACESHIP
    }

    /**
     * Retrieves information about yhr planets and spaceship
     *
     * @param planetName The name of the planet
     * @return The Model.Planet object containing the information about each planet
     */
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

    /**
     * Retrieves a list of Model.CollisionBody objects representing all the planets.
     *
     * @return An ArrayList of Model.CollisionBody objects representing the planets.
     */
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

    /**
     * Creates a Model.Planet object based on the provided line of data.
     *
     * @param line The line of data containing information about the planet
     * @return The created Model.Planet object.
     * @throws IOException If an error occurs while reading the image file.
     */
    private Planet createPlanet(String line) throws IOException {
        Planet planet;
        String[] tempSplit = line.split("\\|");
        String name = tempSplit[0];
        double[] position = {Double.valueOf(tempSplit[1]), Double.valueOf(tempSplit[2]),
                Double.valueOf(tempSplit[3])};
        double[] velocity = {Double.valueOf(tempSplit[4]), Double.valueOf(tempSplit[5]),
                Double.valueOf(tempSplit[6])};
        double mass = Double.valueOf(tempSplit[7]);
        double radius = Double.valueOf(tempSplit[8]);
        Image image = ImageIO.read(new File(tempSplit[9]));
        ;
        planet = new Planet(position, velocity, mass, radius, name, image);
        return planet;
    }
}