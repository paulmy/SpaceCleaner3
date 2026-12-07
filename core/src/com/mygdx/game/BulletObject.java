package com.mygdx.game;

import com.badlogic.gdx.physics.box2d.World;

public class BulletObject extends GameObject{
    BulletObject(String texturePath, int x, int y, int width, int height, World world) {
        super(texturePath, x, y, width, height, world);
    }
}
