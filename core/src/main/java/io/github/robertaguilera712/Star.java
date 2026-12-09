package io.github.robertaguilera712;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;

public class Star extends BaseActor{
    public Star(float x, float y, Stage stage) {
        super(x, y, stage);
        loadTexture("star.png");

        Action pulse = Actions.sequence(
           Actions.scaleTo(1.2f, 1.2f, 0.5f) ,
            Actions.scaleTo(1.0f, 1.0f, 0.0f)
        );
        addAction(Actions.forever(pulse));

        setSpeed(100);
        setMotionAngle(180);
    }

    @Override
    public void act(float dt){
        super.act(dt);

        applyPhysics(dt);

        // remove after moving past lef edge of screen
        if(getX() + getWidth() < 0){
            clearActions();
            remove();
        }
    }
}
