package gpjecc.blogspot.com;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

public class BolaDeSabao extends Movel {
	public BolaDeSabao(Rectangle rectangle, Texture texture) {
		super(rectangle, texture, null);
	}

	@Override
	public void move() {
		getmRectangle().y += 200 * Gdx.graphics.getDeltaTime();
	}

	@Override
	public void handleEvent(OrthographicCamera camera) {
	}
	
}
