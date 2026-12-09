package io.github.robertaguilera712;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Sky extends BaseActor{
    public Sky(float x, float y, Stage stage) {
        super(x, y, stage);
        loadTexture("sky.png");
        setSpeed(25);
        setMotionAngle(180);
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        applyPhysics(delta);

        // if moved complete past left edge of screen:
        // shift right, past other instance
        if (getX() + getWidth() < 0){
            moveBy(2 * getWidth(), 0);
        }

    }
}
