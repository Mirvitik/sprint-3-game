package io.github.some_example_name.objects;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.World;

import io.github.some_example_name.GameSettings;
import io.github.some_example_name.managers.MemoryManager;

public class MonsterObject extends TrashObject {
    public MonsterObject(int width, int height, String texturePath, World world) {
        super(width, height, texturePath, world);
        body.setLinearVelocity(new Vector2(0, -GameSettings.MONSTER_VELOCITY * MemoryManager.loadDifficultyNums()));
    }
}
