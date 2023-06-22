
// import Solvers.AdamsMoulton;
// import Solvers.EulerSolvers;

// import org.junit.jupiter.api.Test;

// import static org.junit.jupiter.api.Assertions.assertEquals;
// public class TestODESolvers {

 
//   @Test
//    public void testEuler() {
//     double[] funcVal = {1.0, 2.0, 3.0};
//     double[] derVal = {2.0, 3.0, 4.0};
//     double[] expected = {1.2, 2.3, 3.4};
//     double[] result = EulerSolvers.EulersStep(funcVal, derVal, 0.1);

//     for (int i = 0; i < expected.length; i++) {
//         assertEquals(expected[i], result[i], 0.0001);
//     }
// }

// @Test
//    public void testEuler2() {
//     double[] funcVal = {2.1, 3.2, 4.3};
//     double[] derVal = {3.2, 4.1, 5.3};
//     double[] expected = {2.42, 3.61, 4.83};
//     double[] result = EulerSolvers.EulersStep(funcVal, derVal, 0.1);

//     for (int i = 0; i < expected.length; i++) {
//         assertEquals(expected[i], result[i], 0.0001); 
//     }
// }
// @Test
//    public void testEuler3() {
//     double[] funcVal = {1054103, 5126635, 5126735};
//     double[] derVal = {415265, 616272, 5162823};
//     double[] expected = {1095629.5, 5188262.2, 5643017.3};
//     double[] result = EulerSolvers.EulersStep(funcVal, derVal, 0.1);

//     for (int i = 0; i < expected.length; i++) {
//         assertEquals(expected[i], result[i], 0.0001); 
//     }
// }
// @Test
//    public void testEuler4() {
//     double[] funcVal = {61623723, 616263, 81829211};
//     double[] derVal = {71830, 612737, 727829};
//     double[] expected = {6.1630906E7, 677536.7, 8.19019939E7};
//     double[] result = EulerSolvers.EulersStep(funcVal, derVal, 0.1);

//     for (int i = 0; i < expected.length; i++) {
//         assertEquals(expected[i], result[i], 0.0001); 
//     }
// }
// @Test
//    public void testEuler5() {
//     double[] funcVal = {0, 0, 0};
//     double[] derVal = {0, 0, 0};
//     double[] expected = {0, 0, 0};
//     double[] result = EulerSolvers.EulersStep(funcVal, derVal, 0.1);

//     for (int i = 0; i < expected.length; i++) {
//         assertEquals(expected[i], result[i], 0.0001); 
// }
//    }
//    @Test
//    void testImprovedEuler() {
//        double[] funcVal = {1.0, 2.0, 3.0};
//        double[] derVal = {2.0, 3.0, 4.0};
//        double[] derValNextApprox = {1.0, 3.0, 5.0};
//        double h = 0.1;
//        double[] expected = {1.15, 2.3, 3.45}; 
//        double[] result = EulerSolvers.nextImprovedEulersStep(funcVal, derVal, derValNextApprox, h);
   
//        for (int i = 0; i < expected.length; i++) {
//            assertEquals(expected[i], result[i], 0.0001); 
//        }
//    }
//    @Test
//    void testImprovedEuler2() {
//        double[] funcVal = {0.0, 0.0, 0.0};
//        double[] derVal = {0.0, 0.0, 0.0};
//        double[] derValNextApprox = {0.0, 0.0, 0.0};
//        double h = 0.1;
//        double[] expected = {0.0, 0.0, 0.0}; 
//        double[] result = EulerSolvers.nextImprovedEulersStep(funcVal, derVal, derValNextApprox, h);
   
//        for (int i = 0; i < expected.length; i++) {
//            assertEquals(expected[i], result[i], 0.0001); 
//        }
//    }
//    @Test
//    void testImprovedEuler3() {
//        double[] funcVal = {61623723, 616263, 81829211};
//        double[] derVal = {71830, 612737, 727829};
//        double[] derValNextApprox = {658944, 587807, 638383};
//        double h = 0.1;
//        double[] expected = {6.16602617E7, 676290.2, 8.18975216E7}; 
//        double[] result = EulerSolvers.nextImprovedEulersStep(funcVal, derVal, derValNextApprox, h);
   
//        for (int i = 0; i < expected.length; i++) {
//            assertEquals(expected[i], result[i], 0.0001); 
//        }
//    }
// //   @Test
// //   void testRungeKutta() {
// //        double[] accel = {1.0, 2.0, 3.0};
// //        double[] oldVelocity = {2.0, 3.0, 4.0};
// //        double timeStep = 0.1;
// //        double[] expected = {2.1, 3.2, 4.3};
// //        double[] result = RungeKutta.rungeKutta4(accel, oldVelocity, timeStep);
// //        for (int i = 0; i < expected.length; i++) {
// //            assertEquals(expected[i], result[i], 0.0001);
// //        }
// //    }
// //    @Test
// //    void testRungeKutta2() {
// //        double[] accel = {5.5, 7.6, 8.2};
// //        double[] oldVelocity = {1.0, 1.0, 1.0};
// //        double timeStep = 0.1;
// //        double[] expected = {1.5500, 1.7600, 1.8200};
// //        double[] result = RungeKutta.rungeKutta4(accel, oldVelocity, timeStep);
// //        for (int i = 0; i < expected.length; i++) {
// //            assertEquals(expected[i], result[i], 0.0001);
// //        }
// //    }
// //    @Test
// //    void testRungeKutta3() {
// //        double[] accel = {1636726, 5162721, 517282};
// //        double[] oldVelocity = {719292, 618298, 617819};
// //        double timeStep = 0.1;
// //        double[] expected = {882964.6, 1134570.1, 669547.2};
// //        double[] result = RungeKutta.rungeKutta4(accel, oldVelocity, timeStep);
// //        for (int i = 0; i < expected.length; i++) {
// //            assertEquals(expected[i], result[i], 0.0001);
// //        }
// //    }
// //
// //    @Test
// //    void testRungeKutta4() {
// //        double[] accel = {0.0, 0.0, 0.0};
// //        double[] oldVelocity = {0.0, 0.0, 0.0};
// //        double timeStep = 0.1;
// //        double[] expected = {0.0, 0.0, 0.0};
// //        double[] result = RungeKutta.rungeKutta4(accel, oldVelocity, timeStep);
// //        for (int i = 0; i < expected.length; i++) {
// //            assertEquals(expected[i], result[i], 0.0001);
// //        }
// //    }
//     @Test 
//     void testAM() {
//         double[] predicted = {1.0, 2.0, 3.0};
//         double[] previousVelocity = {2.0, 3.0, 4.0};
//         double timeStep = 0.1;
//         double[] initialSlope = {1.0, 1.0, 1.0};
//         double[] expected = {1.15, 2.2, 3.25}; 
//         double[] result = AdamsMoulton.adamsMoulton(predicted, previousVelocity, timeStep, initialSlope);
//         for (int i = 0; i < expected.length; i++) {
//             assertEquals(expected[i], result[i], 0.0001); 
//         }
//     }
//     @Test 
//     void testAM2() {
//         double[] predicted = {0.0, 0.0, 0.0};
//         double[] previousVelocity = {0.0, 0.0, 0.0};
//         double timeStep = 0.1;
//         double[] initialSlope = {1.0, 1.0, 1.0};
//         double[] expected = {0.05, 0.05, 0.05}; 
//         double[] result = AdamsMoulton.adamsMoulton(predicted, previousVelocity, timeStep, initialSlope);
//         for (int i = 0; i < expected.length; i++) {
//             assertEquals(expected[i], result[i], 0.0001); 
//         }
//     }

//     @Test 
//     void testAM3() {
//         double[] predicted = {5.23, 3.76, 8.92};
//         double[] previousVelocity = {52.0, 2.4, 5.1};
//         double timeStep = 0.1;
//         double[] initialSlope = {1.0, 1.0, 1.0};
//         double[] expected = {7.8800, 3.9299, 9.225}; 
//         double[] result = AdamsMoulton.adamsMoulton(predicted, previousVelocity, timeStep, initialSlope);
//         for (int i = 0; i < expected.length; i++) {
//             assertEquals(expected[i], result[i], 0.0001); 
//         }
//     }
//     @Test 
//     void testAM4() {
//         double[] predicted = {5.0, 2.0, 3.0};
//         double[] previousVelocity = {2.0, 3.0, 4.0};
//         double timeStep = 0.1;
//         double[] initialSlope = {3.0, 2.0, 1.0};
//         double[] expected = {5.25, 2.25, 3.25}; 
//         double[] result = AdamsMoulton.adamsMoulton(predicted, previousVelocity, timeStep, initialSlope);
//         for (int i = 0; i < expected.length; i++) {
//             assertEquals(expected[i], result[i], 0.0001); 
//         }
//     }

// }
