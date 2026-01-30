package com.pratica7;

import java.io.Serializable;
import java.util.Iterator;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Chuva implements Serializable {

    private transient Texture dropImage; //gota
    private transient Array<Rectangle> raindrops; //gota
    private transient Sound dropSound;

    public Chuva() {
        defineObj();
    }

    public void defineObj (){
        dropImage = new Texture(Gdx.files.internal("assets/droplet.png"));
        dropSound = Gdx.audio.newSound(Gdx.files.internal("assets/drop.wav"));
        // create the raindrops array and spawn the first raindrop
        raindrops = new Array<Rectangle>();
        spawnRaindrop();
    }

    public void spawnRaindrop() {
        Rectangle raindrop = new Rectangle();
        raindrop.x = MathUtils.random(0, 800 - 64);
        raindrop.y = 480;
        raindrop.width = 64;
        raindrop.height = 64;
        raindrops.add(raindrop);
    }

    public void moveGota(Balde bucket) {
        // move the raindrops, remove any that are beneath the bottom edge of
        // the screen or that hit the bucket. In the later case we play back
        // a sound effect as well.
        Iterator<Rectangle> iter = raindrops.iterator();
        while (iter.hasNext()) {
            Rectangle raindrop = iter.next();
            raindrop.y -= 200 * Gdx.graphics.getDeltaTime();
            if (raindrop.y + 64 < 0) {
                iter.remove();
            }
            if (raindrop.overlaps(bucket.getBucket())) {
                dropSound.play();
                iter.remove();
            }
        }
    }

    public void drawGotas(SpriteBatch batch) {

        for (Rectangle raindrop : raindrops) {
            batch.draw(dropImage, raindrop.x, raindrop.y);
        }
    }

    //Getters
    public Array<Rectangle> getArray() {
        return raindrops;
    }

    public Texture getImage() {
        return dropImage;
    }

    public Sound getSound() {
        return dropSound;
    }

}
