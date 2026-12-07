package com.mygdx.game;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.mygdx.game.screens.GameSettings;
import com.mygdx.game.screens.ScreenGame;

public class MyGdxGame extends Game {
	public SpriteBatch batch;
	public OrthographicCamera camera;


	public ScreenGame screenGame;
//	public ScreenRestart screenRestart;
//	public ScreenMenu screenMenu;

	@Override
	public void create () {
		batch = new SpriteBatch();
		camera = new OrthographicCamera();
		camera.setToOrtho(false, GameSettings.SCREEN_WIDTH, GameSettings.SCREEN_HEIGHT);
//		screenGame = new ScreenGame(this);
//		screenMenu = new ScreenMenu(this);
//		screenRestart = new ScreenRestart(this);

		setScreen(screenGame);

	}



	@Override
	public void dispose () {


		batch.dispose();
	}
}