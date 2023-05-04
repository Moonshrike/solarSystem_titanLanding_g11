package main.java.phase1;

public class RungeKutta {
        public static void rungeKutta4(int timeStep) {
            for (Planet planets : CosmicEntityPanelEnv.planetsList) {
                double[] force = PhysicsState.getGravitationalForce(planets);
                double[] accel = new double[3];
                double[] oldVelocity = planets.getVelocity();
                double[] oldPosition = planets.getPosition();
                double mass = planets.getMass();
                double[][] kVelocity = new double[4][3];
                double[][] kPosition = new double[4][3];

                for (int i = 0; i < 3; i++) {
                    accel[i] = force[i] / mass;
                    kVelocity[0][i] = timeStep * accel[i];
                    kPosition[0][i] = timeStep * oldVelocity[i];
                }

                for (int j = 1; j < 4; j++) {
                    double[] velo = new double[3];

                    for (int i = 0; i < 3; i++) {
                        velo[i] = oldVelocity[i] + kVelocity[j - 1][i] / 2;
                    }

                    for (int i = 0; i < 3; i++) {
                        accel[i] = force[i] / mass;
                        kVelocity[j][i] = timeStep * accel[i];
                        kPosition[j][i] = timeStep * velo[i];
                    }
                }

                double[] newVelocity = new double[3];
                double[] newPosition = new double[3];

                for (int i = 0; i < 3; i++) {
                    newVelocity[i] = oldVelocity[i] + (kVelocity[0][i] + 2 * kVelocity[1][i] + 2 * kVelocity[2][i] + kVelocity[3][i]) / 6;
                    newPosition[i] = oldPosition[i] + (kPosition[0][i] + 2 * kPosition[1][i] + 2 * kPosition[2][i] + kPosition[3][i]) / 6;
                }

                planets.setVelocity(newVelocity);
                planets.setPosition(newPosition);
            }
        }

    }


