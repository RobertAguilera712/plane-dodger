package io.github.robertaguilera712;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Sparkle extends BaseActor{
    public Sparkle(float x, float y, Stage stage) {
        super(x, y, stage);

        loadAnimationFromSheet("sparkle.png", 8, 8, 0.02f, false);
    }

    @Override
    public void act(float delta) {
        super.act(delta);
        if (isAnimationFinished())
            remove();
    }
}
