package main.java;

import java.awt.Image;
import java.io.*;
import java.io.ObjectInputStream.GetField;
import java.util.Arrays;

import javax.imageio.ImageIO;

public class GetData {

    public enum PlanetName {SUN, MERCURY, VENUS, EARTH, MOON, MARS, JUPITER, SATURN, TITAN, NEPTUNE, URANUS, SPACESHIP}

    public Planet getDataPlanet(PlanetName planetName) throws IOException {

        Planet planet = null;
        
        FileReader fr = new FileReader("src/main/java/data.txt");
        BufferedReader br = new BufferedReader(fr);
        String line;

        try {

            while ((line = br.readLine()) != null) {
                if(line.toUpperCase().indexOf(planetName.toString()) != -1) {
                    String[] tempSplit =line.split("\\|");
                    System.out.println("loading : " + line);
                    String name = tempSplit[0];
                    double[] position = {Double.valueOf(tempSplit[1]), Double.valueOf(tempSplit[2]), Double.valueOf(tempSplit[3])};
                    double[] velocity = {Double.valueOf(tempSplit[4]), Double.valueOf(tempSplit[5]), Double.valueOf(tempSplit[6])};
                    double mass = Double.valueOf(tempSplit[7]);
                    double radius = Double.valueOf(tempSplit[8]);
                    Image image = ImageIO.read(new File(tempSplit[9]));;
                    planet = new Planet(position, velocity, mass, radius, name, image);


                }
                
            }
        } finally {
            br.close();
        }
        

        return planet;
        
    }

     public static void main(String[] args) throws IOException {
        
         GetData getData = new GetData();
         Planet moon = getData.getDataPlanet(GetData.PlanetName.MOON);
     }
}