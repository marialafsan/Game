package com.warriorGame;


import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends ApplicationAdapter {

    private static final float WORLD_WIDTH = 1920f;
    private static final float WORLD_HEIGHT = 1080f;
    private static final float GROUND_Y= 70f; /* Posición del suelo en cuanto al eje Y */

    private SpriteBatch batch;
    private OrthographicCamera camera;
    private FitViewport viewport; /* Para mostrar el fondo en un marco y no estirar la imagen en distintos tamaños de pantalla */
    private Texture background;

    /* -- Héroe -- */

    private float heroeX, heroeY, heroeW, heroeH;
    private boolean playerFacingRight = true;
    private Texture heroe;


    @Override
    public void create() {

        /* -- Inicializamos las variables -- */
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);

        /* -- Fondo -- */
        background = new Texture("background.png");

        /* -- Cargamos al héroe -- */
        heroe = new Texture("hero_walk_03.png");
        heroe.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest); /* Para mantener el pixel art sin emborronar */
        heroeW = heroe.getWidth();
        heroeH = heroe.getHeight();

        /* -- Reseteamos las posiciones de los personajes -- */
        resetPosiciones();

    }

    /* -- Devuelve a los personajes a la posición inicial -- */
    private void resetPosiciones() {
        heroeX = 200;
        heroeY = GROUND_Y;
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);  /* Para mantener el fondo visible en el marco */
    }

    @Override
    public void render() {
        /* Limpiamos la pantalla */
        ScreenUtils.clear(0, 0, 0, 1);

        /* Actualizamos la vista del juego */
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);

        /* Dibujamos el fondo */
        batch.begin();
        batch.draw(background, 0, 0, WORLD_WIDTH, WORLD_HEIGHT);

        /* Dibujamos al héroe */
        batch.draw(background, 0, 0, WORLD_WIDTH, WORLD_HEIGHT);
        batch.draw(heroe, heroeX, heroeY, heroeW, heroeH);

        /* Fin del dibujado */
        batch.end();
    }


    @Override
    public void dispose() {
        /* Liberamos los recursos al cerrar el juego */
        batch.dispose();
        background.dispose();
        heroe.dispose();
    }
}
