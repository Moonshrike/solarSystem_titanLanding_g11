package main.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import main.java.GetData;
import main.java.Planet;

public class TestGetData {
    
    @Test
    public void testGetData() throws IOException {
        
        GetData getData = new GetData();
        Planet sun = getData.getDataPlanet(GetData.PlanetName.SUN);
        
        assertNotNull("Sun should not be null",sun);
        assertEquals("Sun", sun.getName());
        
    }
}