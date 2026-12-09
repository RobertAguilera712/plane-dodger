package io.github.robertaguilera712;

public class PlaneDodgerGame extends BaseGame{

    @Override
    public void create() {
        super.create();
        setActiveScreen(new LevelScreen());
    }
}
