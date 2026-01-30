package com.pratica7;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input.Keys;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.graphics.OrthographicCamera;
import java.io.Serializable;

public class Balde implements Serializable {
    private transient Texture bucketImage;
    private Rectangle bucket;

    public Balde(float x, float y, float w, float h){
        bucket = new Rectangle();
        bucketImage = new Texture(Gdx.files.internal("assets/bucket.png"));
        bucket.x = x;
        bucket.y = y;
        bucket.width = w;
        bucket.height = h;
    }

    public void moveBalde(OrthographicCamera camera){
        if(Gdx.input.isTouched()) {
            Vector3 touchPos = new Vector3();
            touchPos.set(Gdx.input.getX(), Gdx.input.getY(), 0);
            camera.unproject(touchPos);
            bucket.x = touchPos.x - 64 / 2;
            //System.out.println("Mouse");
        }
        if(Gdx.input.isKeyPressed(Keys.LEFT)){
            bucket.x -= 200 * Gdx.graphics.getDeltaTime();
        }
        if(Gdx.input.isKeyPressed(Keys.RIGHT)){
            bucket.x += 200 * Gdx.graphics.getDeltaTime();
        }
        testaLimites();
    }

    public void testaLimites(){
        // make sure the bucket stays within the screen bounds
        if(bucket.x < 0) bucket.x = 0;;
        if(bucket.x > 800 - 64) bucket.x = 800 - 64;
    }

    public void drawBalde(SpriteBatch batch) {
        bucketImage = new Texture(Gdx.files.internal("assets/bucket.png"));
        batch.draw(bucketImage, bucket.x, bucket.y);
    }

    //Getters
    public float getX() {
        return bucket.x;
    }
    public float getY() {
        return bucket.y;
    }
    public Rectangle getBucket() {
        return bucket;
    }
    public Texture getImage() {
        return bucketImage;
    }

    //Setters
    public void setX(float posX) {
        bucket.x = posX;
    }
}