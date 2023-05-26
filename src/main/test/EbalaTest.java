package main.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import main.java.NumericalMethods;
import org.junit.jupiter.api.Test;
public class EbalaTest {

 
  @Test
   public void testEuler() {
    double[] funcVal = {1.0, 2.0, 3.0};
    double[] derVal = {2.0, 3.0, 4.0};
    double[] expected = {1.2, 2.3, 3.4};
    double[] result = NumericalMethods.nextEulersStep(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001);
    }
}

@Test
   public void testEuler2() {
    double[] funcVal = {2.1, 3.2, 4.3};
    double[] derVal = {3.2, 4.1, 5.3};
    double[] expected = {2.42, 3.61, 4.83};
    double[] result = NumericalMethods.nextEulersStep(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
    }
}
@Test
   public void testEuler3() {
    double[] funcVal = {1054103, 5126635, 5126735};
    double[] derVal = {415265, 616272, 5162823};
    double[] expected = {1095629.5, 5188262.2, 5643017.3};
    double[] result = NumericalMethods.nextEulersStep(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
    }
}
@Test
   public void testEuler4() {
    double[] funcVal = {61623723, 616263, 81829211};
    double[] derVal = {71830, 612737, 727829};
    double[] expected = {6.1630906E7, 677536.7, 8.19019939E7};
    double[] result = NumericalMethods.nextEulersStep(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
    }
}
@Test
   public void testEuler5() {
    double[] funcVal = {0, 0, 0};
    double[] derVal = {0, 0, 0};
    double[] expected = {0, 0, 0};
    double[] result = NumericalMethods.nextEulersStep(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
}
   }
   @Test
   void testImprovedEuler() {
       double[] funcVal = {1.0, 2.0, 3.0};
       double[] derVal = {2.0, 3.0, 4.0};
       double[] derValNextApprox = {1.0, 3.0, 5.0};
       double h = 0.1;
       double[] expected = {1.15, 2.3, 3.45}; // Updated expected output based on your formula
       double[] result = NumericalMethods.nextImprovedEulersStep(funcVal, derVal, derValNextApprox, h);
   
       for (int i = 0; i < expected.length; i++) {
           assertEquals(expected[i], result[i], 0.0001); // Use a delta value for floating-point comparisons
       }
   }
   @Test
   void testImprovedEuler2() {
       double[] funcVal = {0.0, 0.0, 0.0};
       double[] derVal = {0.0, 0.0, 0.0};
       double[] derValNextApprox = {0.0, 0.0, 0.0};
       double h = 0.1;
       double[] expected = {0.0, 0.0, 0.0}; // Updated expected output based on your formula
       double[] result = NumericalMethods.nextImprovedEulersStep(funcVal, derVal, derValNextApprox, h);
   
       for (int i = 0; i < expected.length; i++) {
           assertEquals(expected[i], result[i], 0.0001); // Use a delta value for floating-point comparisons
       }
   }
   @Test
   void testImprovedEuler3() {
       double[] funcVal = {61623723, 616263, 81829211};
       double[] derVal = {71830, 612737, 727829};
       double[] derValNextApprox = {658944, 587807, 638383};
       double h = 0.1;
       double[] expected = {6.16602617E7, 676290.2, 8.18975216E7}; // Updated expected output based on your formula
       double[] result = NumericalMethods.nextImprovedEulersStep(funcVal, derVal, derValNextApprox, h);
   
       for (int i = 0; i < expected.length; i++) {
           assertEquals(expected[i], result[i], 0.0001); 
       }
   }
//    @Test void testPredictAndCorrect() {
//     double[] previousValues = {1.0, 2.0, 3.0};
//     double[] previousVelocity = {0.1, 0.2, 0.3};
//     double timeStep = 0.01;
//     double[] result = NumericalMethods.predictAndCorrect(previousValues, previousVelocity, timeStep);
//     double[] expected = {0.0, 0.0, 0.0};

//     for (int i = 0; i < expected.length; i++) {
//         assertEquals(expected[i], result[i], 0.0001);
//     }
//}


}
