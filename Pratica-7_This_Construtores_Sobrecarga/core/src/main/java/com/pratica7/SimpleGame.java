package com.pratica7;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.TimeUtils;

public class SimpleGame extends ApplicationAdapter {

    private Music rainMusic;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    Balde bucket;
    Chuva raindrops;

    private long lastDropTime;

    @Override
    public void create() {

        // load the drop sound effect and the rain background "music"
        rainMusic = Gdx.audio.newMusic(Gdx.files.internal("assets/rain.mp3"));

        // start the playback of the background music immediately
        rainMusic.setLooping(true);
        rainMusic.play();

        // create the camera and the SpriteBatch
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        batch = new SpriteBatch();

        // create the bucket and the raindrops
        bucket = new Balde((800 / 2 - 64 / 2), 20, 64, 64);
        raindrops = new Chuva();

        //pega balde e chuva do arquivo
            /* descomentar depois de rodar a primeira vez, pq aí terá save
        try {
            File f = new File("assets/save.bin");
            FileInputStream fos = new FileInputStream(f);
            ObjectInputStream os = new ObjectInputStream(fos);
            bucket = (Balde) os.readObject();
            raindrops = (Chuva) os.readObject();
            raindrops.defineObj();
            os.close();
        } catch (IOException e) {
            System.out.println("Erro ao abrir arquivo.");
        } catch (ClassNotFoundException ce) {
            System.out.println("Objeto não encontrado.");
        }
            */
        /*
         x = 800 / 2 - 64 / 2; // center the bucket horizontally
         y = 20; // bottom left corner of the bucket is 20 pixels above the bottom screen edge
         width = 64;
         height = 64;
         */
    }

    @Override
    public void render() {
        // clear the screen with a dark blue color. The
        // arguments to glClearColor are the red, green
        // blue and alpha component in the range [0,1]
        // of the color to be used to clear the screen.
        Gdx.gl.glClearColor(0, 0, 0.2f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // tell the camera to update its matrices.
        camera.update();

        // tell the SpriteBatch to render in the
        // coordinate system specified by the camera.
        batch.setProjectionMatrix(camera.combined);

        // begin a new batch and draw the bucket and
        // all drops
        batch.begin();
        bucket.drawBalde(batch);
        raindrops.drawGotas(batch); //desenha gota
        batch.end();

        // moves the bucket
        bucket.moveBalde(camera);

        // check if we need to create a new raindrop
        if (TimeUtils.nanoTime() - lastDropTime > 1000000000) {
            raindrops.spawnRaindrop();
            lastDropTime = TimeUtils.nanoTime();
        }

        raindrops.moveGota(bucket);
    }

    @Override
    public void dispose() {
        // save the game
        try {
            File f = new File("assets/save.bin");
            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream os = new ObjectOutputStream(fos);
            os.writeObject(bucket);
            os.writeObject(raindrops);
            System.out.println("Arquivo salvo com sucesso");
        } catch (IOException e) {
            //e.printStackTrace();
            System.out.println("Erro ao gravar objeto.");
        }

        // dispose of all the native resources
        raindrops.getImage().dispose();
        bucket.getImage().dispose();
        raindrops.getSound().dispose();
        rainMusic.dispose();
        batch.dispose();
    }
}
