package main.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import main.java.PlanetFactory;
import main.java.Planet;

public class TestPlanetFactory {
    
    @Test
    public void TestPlanetFactory() throws IOException {
        
        PlanetFactory planetFactory = new PlanetFactory();
        Planet sun = planetFactory.getPlanet(PlanetFactory.PlanetName.SUN);
        
        assertNotNull("Sun should not be null",sun);
        assertEquals("Sun", sun.getName());
        
    }
}