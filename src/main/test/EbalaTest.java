import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
public class EbalaTest {

 
  @Test
   public void testEuler() {
    double[] funcVal = {1.0, 2.0, 3.0};
    double[] derVal = {2.0, 3.0, 4.0};
    double[] expected = {1.2, 2.3, 3.4};
    double[] result = NumericalMethods.eulersMethod(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001);
    }
}

@Test
   public void testEuler2() {
    double[] funcVal = {2.1, 3.2, 4.3};
    double[] derVal = {3.2, 4.1, 5.3};
    double[] expected = {2.42, 3.61, 4.83};
    double[] result = NumericalMethods.eulersMethod(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
    }
}
@Test
   public void testEuler3() {
    double[] funcVal = {1054103, 5126635, 5126735};
    double[] derVal = {415265, 616272, 5162823};
    double[] expected = {1095629.5, 5188262.2, 5643017.3};
    double[] result = NumericalMethods.eulersMethod(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
    }
}
@Test
   public void testEuler4() {
    double[] funcVal = {61623723, 616263, 81829211};
    double[] derVal = {71830, 612737, 727829};
    double[] expected = {6.1630906E7, 677536.7, 8.19019939E7};
    double[] result = NumericalMethods.eulersMethod(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
    }
}
@Test
   public void testEuler5() {
    double[] funcVal = {0, 0, 0};
    double[] derVal = {0, 0, 0};
    double[] expected = {0, 0, 0};
    double[] result = NumericalMethods.eulersMethod(funcVal, derVal, 0.1);

    for (int i = 0; i < expected.length; i++) {
        assertEquals(expected[i], result[i], 0.0001); 
}
   }
@Test void testImprovedEuler(){
    double[] funcVal = {1.0, 2.0, 3.0};
    double[] derVal = {2.0, 3.0, 4.0};
    double h = 0.1;
    double[] expected = {1.1560, 2.2615, 3.3670}; 
    double[] result = NumericalMethods.improvedEulersMethod(funcVal, derVal, h);

    for (int i = 0; i < expected.length; i++) {
      assertEquals(expected[i], result[i], 0.0001); 
  }
}
@Test void testImprovedEuler1(){
  double[] funcVal = {0, 0, 0};
  double[] derVal = {0, 0, 0};
  double h = 0.1;
  double[] expected = {0, 0, 0}; 
  double[] result = NumericalMethods.improvedEulersMethod(funcVal, derVal, h);

  for (int i = 0; i < expected.length; i++) {
    assertEquals(expected[i], result[i], 0.0001); 
}
}


}
