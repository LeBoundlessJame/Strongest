package com.boundless.client.anims;

import com.zigythebird.playeranimcore.animation.AnimationController;
import com.zigythebird.playeranimcore.molang.MolangLoader;
import com.zigythebird.playeranimcore.molang.QueryBinding;
import team.unnamed.mocha.MochaEngine;

import static com.zigythebird.playeranimcore.molang.MolangLoader.setDoubleQuery;

public class BoundlessMolangLoader {
    public static MochaEngine<AnimationController> createNewEngine(AnimationController controller) {
        MochaEngine<AnimationController> engine = MolangLoader.createNewEngine(controller);
        QueryBinding<AnimationController> queryBinding = new QueryBinding(controller);
        setDoubleQuery(queryBinding, "anim_time", AnimationController::getAnimationTime);
        setDoubleQuery(queryBinding, "controller_speed", AnimationController::getAnimationSpeed);
        // TODO Add an event so people can register their own MoLang queries.
        BoundlessMolangQueries.setDefaultQueryValues(queryBinding);
        queryBinding.block();
        engine.scope().set("query", queryBinding);
        engine.scope().set("q", queryBinding);
        return engine;
    }
}
