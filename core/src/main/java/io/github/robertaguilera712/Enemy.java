package io.github.robertaguilera712;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Enemy extends  BaseActor{
    public Enemy(float x, float y, Stage stage) {
        super(x, y, stage);
        String [] filenames = {"planeRed0.png", "planeRed1.png", "planeRed2.png", "planeRed1.png"};

        loadAnimationFromFiles(filenames, 0.1f, true);
        setSpeed(100);
        setMotionAngle(180);
        setBoundaryPolygon(8);
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        applyPhysics(delta);
    }
}
