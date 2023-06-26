package Controllers;

import SpaceObjects.CollisionBody;

public interface Controller {
    boolean isLanded(CollisionBody titan, CollisionBody spaceship);

    boolean isLandedSafely();
}
