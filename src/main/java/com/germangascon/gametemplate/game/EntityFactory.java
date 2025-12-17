package com.germangascon.gametemplate.game;

import com.germangascon.gametemplate.core.GameScene;
import com.germangascon.gametemplate.entities.Entity;
import com.germangascon.gametemplate.game.entities.*;
import com.germangascon.gametemplate.math.Vector2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * <p><strong>EntityFactory</strong></p>
 * <p>Descripción</p>
 * License: 🅮 Public Domain<br />
 * Created on: 2025-12-15<br />
 *
 * @author Germán Gascón <ggascon@gmail.com>
 * @version 0.0.1
 * @since 0.0.1
 **/
public class EntityFactory {
    private final GameScene gameScene;
    private final HashMap<Class<?>, List<Vector2>> waypointsMap;

    public EntityFactory(GameScene gameScene) {
        waypointsMap = new HashMap<>();
        generateWaypoints();
        this.gameScene = gameScene;
    }

    private void generateWaypoints() {
        List<Vector2> tankWaypoints = new ArrayList<>();
        tankWaypoints.add(new Vector2(192, 370));
        tankWaypoints.add(new Vector2(194, 378));
        tankWaypoints.add(new Vector2(197, 387));
        tankWaypoints.add(new Vector2(199, 392));
        tankWaypoints.add(new Vector2(205, 403));
        tankWaypoints.add(new Vector2(212, 412));
        tankWaypoints.add(new Vector2(230, 422));
        tankWaypoints.add(new Vector2(243, 429));
        tankWaypoints.add(new Vector2(577, 429));
        tankWaypoints.add(new Vector2(593, 423));
        tankWaypoints.add(new Vector2(602, 416));
        tankWaypoints.add(new Vector2(609, 406));
        tankWaypoints.add(new Vector2(612, 400));
        tankWaypoints.add(new Vector2(615, 392));
        tankWaypoints.add(new Vector2(617, 374));
        tankWaypoints.add(new Vector2(617, 287));
        tankWaypoints.add(new Vector2(621, 283));
        tankWaypoints.add(new Vector2(627, 272));
        tankWaypoints.add(new Vector2(637, 261));
        tankWaypoints.add(new Vector2(651, 253));
        tankWaypoints.add(new Vector2(672, 248));
        tankWaypoints.add(new Vector2(800, 248));
        waypointsMap.put(Tank.class, tankWaypoints);
    }

    public Tank spawnTank(float x, float y, int level) {
        // TODO: ajustar propiedades según el nivel
        Tank tank = new Tank(x, y, 5, 1, 170, waypointsMap.get(Tank.class));
        gameScene.spawn(tank);
        return tank;
    }

    public Tower spawnTower(float x, float y, int level) {
        // TODO: ajustar propiedades según el nivel
        Tower tower = new Tower(x, y, 10, 1, 300, 0.8f);
        gameScene.spawn(tower);
        return tower;
    }

    public Bullet spawnBullet(Entity owner, float x, float y, Vector2 target, int level) {
        // TODO: ajustar propiedades según el nivel
        Bullet bullet = new Bullet(owner, x, y, 1, target);
        gameScene.spawn(bullet);
        return bullet;
    }

    public AIBullet spawnAIBullet(Entity owner, float x, float y, Vector2 target, int level) {
        // TODO: ajustar propiedades según el nivel
        AIBullet aiBullet = new AIBullet(owner, x, y, 1, target);
        gameScene.spawn(aiBullet);
        return aiBullet;
    }

    public <T extends Entity> Spawner spawnSpawner(Class<T> entityClass, float x, float y, float cooldown, int level) {
        if (entityClass == Tank.class) {
            Spawner spawner = new Spawner(Tank.class, x, y, 1, 0, cooldown, level);
            gameScene.spawn(spawner);
            return spawner;
        } else {
            throw new UnsupportedOperationException("Not supported yet.");
        }
    }
}
