package io.github.robertaguilera712;

import com.badlogic.gdx.scenes.scene2d.Stage;

public class Plane extends BaseActor{
    public Plane(float x, float y, Stage stage) {
        super(x, y, stage);
        String[] filenames = {"planeGreen0.png", "planeGreen1.png", "planeGreen2.png", "planeGreen1.png"};
        loadAnimationFromFiles(filenames, 0.1f, true);

        setMaxSpeed(800);
        setBoundaryPolygon(8);
    }

    @Override
    public void act(float delta) {
        super.act(delta);

        // simulate force of gravity
        setAcceleration(800);
        accelerateAtAngle(270);
        applyPhysics(delta);

        // stop plane from passing through the gound
        for (BaseActor g: BaseActor.getList(this.getStage(), Ground.class.getName())){
            if (this.overlaps(g)){
                setSpeed(0);
                preventOverlap(g);
            }
        }

        // stop plane from moving past top of the screen
        if (getY() + getHeight() > getWorldBounds().height){
           setSpeed(0);
           boundToWorld();
        }
    }

    public void boost(){
        setSpeed(300);
        setMotionAngle(90);
    }


}
