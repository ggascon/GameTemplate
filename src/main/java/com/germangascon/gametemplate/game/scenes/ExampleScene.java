package com.germangascon.gametemplate.game.scenes;

import com.germangascon.gametemplate.core.Config;
import com.germangascon.gametemplate.core.GameScene;
import com.germangascon.gametemplate.entities.Entity;
import com.germangascon.gametemplate.game.EntityFactory;
import com.germangascon.gametemplate.game.entities.Tank;
import com.germangascon.gametemplate.math.Vector2;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.List;

/**
 * <p><strong>Game</strong></p>
 * <p>Descripción</p>
 * License: 🅮 Public Domain<br />
 * Created on: 2025-12-12<br />
 *
 * @author Germán Gascón <ggascon@gmail.com>
 * @version 0.0.1
 * @since 0.0.1
 **/
public class ExampleScene extends GameScene {
    private final EntityFactory entityFactory;

    public ExampleScene() {
        this.entityFactory = new EntityFactory(this);
        spawnEntities();
    }

    @Override
    protected void reset() {
        super.reset();
        spawnEntities();
    }

    @Override
    public EntityFactory getEntityFactory() {
        return entityFactory;
    }

    private void spawnEntities() {
        /*
        waypoints.add(new Vector2(210, 445));
        waypoints.add(new Vector2(600, 445));
         */
        entityFactory.spawnSpawner(Tank.class, 192, 0, 2, 1);
        //  entityFactory.spawnTank(210, 0, 1);
        // entityFactory.spawnTank(800, 500, 1);

        entityFactory.spawnTower(260, 345, 1);
        entityFactory.spawnTower(580, 215, 1);
    }

    @Override
    public void loadAssets() {
        try {
            assetManager.loadSprite("/img/background.png");
            assetManager.loadSprite("/img/tank.png");
            assetManager.loadSprite("/img/bullet.png");
            assetManager.loadSprite("/img/tower.png");
        } catch (IOException e) {
            throw new RuntimeException("Error cargando assets", e);
        }
    }

    @Override
    public void processInput() {
        List<Entity> entities = getEntities();
        int mouseX = inputManager.getMouseX();
        int mouseY = inputManager.getMouseY();

        if (Config.SHOW_DEBUG) {
            addDebugInfo("Mouse", "(" + mouseX + ", " + mouseY + ")");
        }

        if (inputManager.hasLeftClick()) {
            if (Config.SHOW_DEBUG) {
                addDebugInfo("LeftClick", "(" + mouseX + ", " + mouseY + ")");
            }

            if (!entities.isEmpty() && entities.getFirst() instanceof Tank entity) {
                entityFactory.spawnBullet(entity, entity.getX(), entity.getY(), new Vector2(mouseX, mouseY), 1);
            }
        }

        if (inputManager.hasMiddleClick()) {
            if (Config.SHOW_DEBUG) {
                addDebugInfo("MiddleClick", "(" + mouseX + ", " + mouseY + ")");
            }
            if (entities.size() > 1 && entities.getFirst() instanceof Tank entity) {
                entityFactory.spawnBullet(entity, entity.getX(), entity.getY(), entities.get(1).getPosition(), 1);
            }
        }

        if (inputManager.hasRightClick()) {
            if (Config.SHOW_DEBUG) {
                addDebugInfo("RightClick", "(" + mouseX + ", " + mouseY + ")");
            }
            // Ejemplo: mover la primera entidad dinámica al punto clicado
            if (!entities.isEmpty() && entities.getFirst() instanceof Tank entity) {
                entity.getPosition().set(mouseX, mouseY);
                // entity.goToNearestWaypoint();
                entity.goToNearestWaypointNoBacktrack();
                /*
                entity.getPosition().set(mouseX, mouseY);
                entity.reset();
                 */
            }
        }

        if (inputManager.isKeyJustPressed(KeyEvent.VK_G)) {
            Config.SHOW_GRID = !Config.SHOW_GRID;
        }

        if (inputManager.isKeyJustPressed(KeyEvent.VK_F3)) {
            Config.SHOW_DEBUG = !Config.SHOW_DEBUG;
        }

        if (inputManager.isKeyJustPressed(KeyEvent.VK_F4)) {
            Config.SHOW_HITBOXES = !Config.SHOW_HITBOXES;
        }

        if (inputManager.isKeyJustPressed(KeyEvent.VK_R)) {
            reset();
        }

        if (inputManager.isKeyJustPressed(KeyEvent.VK_P)) {
            pause();
        }
    }

    @Override
    public void draw(Graphics2D g) {
        // Fondo
        Image bg = assetManager.getSprite("/img/background.png");
        if (bg != null) {
            g.drawImage(bg, 0, 0, engine.getWidth(), engine.getHeight(), null);
        }

        // Entidades
        for (Entity entity : getEntities()) {
            drawEntity(g, entity);
        }
    }
}
