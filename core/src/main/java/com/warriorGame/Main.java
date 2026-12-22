package com.warriorGame;


import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.math.MathUtils;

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
    private Texture heroe_izq;

    /* -- Lobo -- */

    private float loboX = 1300, loboY = GROUND_Y, loboW, loboH; /* Colocamos al lobo en el suelo, a distancia del jugador */
    private Texture lobo;

    /* -- Hitboxes para colisiones -- */
    private final Rectangle heroeBox = new Rectangle();
    private final Rectangle wolfBox = new Rectangle();

    /* -- Pop-up combate -- */
    private Texture popUp;

    private boolean combate = false;


    @Override
    public void create() {

        /* -- Inicializamos las variables -- */
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        viewport = new FitViewport(WORLD_WIDTH, WORLD_HEIGHT, camera);


        /* -- Fondo -- */
        background = new Texture("background.png");


        /* -- Cargamos al héroe -- */
        heroe = new Texture("hero_right.png");
        heroe_izq = new Texture("hero_left.png");

        heroe.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest); /* Para mantener el pixel art sin emborronar */
        heroe_izq.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        heroeW = heroe.getWidth();
        heroeH = heroe.getHeight();


        /* -- Cargamos al lobo -- */
        lobo = new Texture("wolf_prowl_left.png");

        lobo.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);

        loboW = lobo.getWidth();
        loboH = lobo.getHeight();


        /* -- Pop-up combate -- */
        popUp = new Texture("encounter.png");
        popUp.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);


        /* -- Reseteamos las posiciones de los personajes -- */
        resetPosiciones();

    }

    /* -- Devuelve a los personajes a la posición inicial -- */
    private void resetPosiciones() {
        heroeX = 200;
        heroeY = GROUND_Y;

        loboX = 1300;
        loboY = GROUND_Y;
    }

    @Override
    public void resize(int width, int height) {
        viewport.update(width, height, true);  /* Para mantener el fondo visible en el marco */
    }

    @Override
    public void render() {

        float delta = Gdx.graphics.getDeltaTime();

        /* Actualizamos la posición del héroe con los inputs del teclado */
        moveHeroe(delta);

        /* Actualizamos la posición del lobo */
        moveLobo(delta);

        /* Colisiones */

        if (!combate) {
            if (heroeBox.overlaps(wolfBox)) {
                combate = true;          // el pop-up se dibuja abajo, al final
            }
        } else {
            if (Gdx.input.isKeyJustPressed(Input.Keys.ENTER)) {
                combate = false;
                resetPosiciones();       // ahora, al cerrar el pop-up
            }
        }

        /* Limpiamos la pantalla */
        ScreenUtils.clear(0, 0, 0, 1);

        /* -- Hitboxes -- */
        heroeBox.set(heroeX + 50, heroeY, heroeW - 100, heroeH);
        wolfBox.set(loboX, loboY, loboW, loboH);

        /* Actualizamos la vista del juego */
        viewport.apply();
        batch.setProjectionMatrix(camera.combined);

        /* Dibujamos el fondo */
        batch.begin();

        batch.draw(background, 0, 0, WORLD_WIDTH, WORLD_HEIGHT);


        /* Dibujamos al héroe (si mira a la izquierda ponemos el sprite izquierdo y viceversa) */

        if (playerFacingRight) {
            batch.draw(heroe, heroeX, heroeY, heroeW, heroeH);
        } else {
            batch.draw(heroe_izq, heroeX, heroeY, heroeW, heroeH);
        }

        /* Dibujamos al lobo */

        batch.draw(lobo, loboX, loboY, loboW, loboH);


        /* Pop up */
        if (combate) {
            batch.draw(popUp, 0, 0, WORLD_WIDTH, WORLD_HEIGHT);
        }

        /* Fin del dibujado */
        batch.end();
    }

    // -- Usamos delta para que la velocidad de dibujado sea la misma en distintos dispositivos y pantallas --
    /* -- Lectura del teclado y movimiento del héroe -- */
    private void moveHeroe(float delta) {


        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) {
            heroeX += 300 * delta;
            playerFacingRight = true;
        }
        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) {
            heroeX -= 300 * delta;
            playerFacingRight = false;
        }

        /* Limitamos la posición del héroe dentro del mundo (entre el valor 0 y el ancho del mundo - el ancho del héroe) */
        heroeX = MathUtils.clamp(heroeX, 0, WORLD_WIDTH - heroeW);

    }

    /* -- Movimiento del lobo hacia la izquierda. Si llega al borde resetea la posición -- */
    private void moveLobo(float delta) {
        loboX -= 100 * delta;

        if (loboX < 0) {
            loboX = Gdx.graphics.getWidth();
        };
    }


    @Override
    public void dispose() {
        /* Liberamos los recursos al cerrar el juego */
        batch.dispose();
        background.dispose();
        heroe.dispose();
        lobo.dispose();
    }
}
