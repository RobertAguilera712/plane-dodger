package io.github.robertaguilera712;

import com.badlogic.gdx.scenes.scene2d.Action;
import com.badlogic.gdx.scenes.scene2d.Actor;

public class SceneSegment {
    private Actor actor;
    private Action action;

    public SceneSegment(Actor actor, Action action){
        this.actor = actor;
        this.action = action;
    }

    public void start(){
        actor.clearActions();
        actor.addAction(action);
    }

    public boolean isFinished(){
        return (actor.getActions().size == 0);
    }

    public void finish(){
        // simulate 100000 seconds elapsed to complete in-progress actions
        if (actor.hasActions())
            actor.getActions().first().act(100000);

        // remove any remaining actions
        actor.clearActions();
    }
}
