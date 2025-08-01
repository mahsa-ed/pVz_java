import javafx.animation.Timeline;

import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.animation.KeyFrame;
import javafx.animation.Animation;
import javafx.util.Duration;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import javafx.scene.control.ScrollPane;
import javafx.application.Platform;

public class ZombieSpawner {
    public static Timeline zombieSpawnTimeLine;
    private static double counter =0;

    public static void SinglePlayerSpawnZombie(Stage myStage) {
        Graphic myGraphic = new Graphic();
        Logic mLogic = new Logic();
        Random random = new Random();
        zombieSpawnTimeLine = new Timeline(new KeyFrame(Duration.seconds(0.5), ev -> {
            counter += 0.5;
            Zombie newZombie = null;

            if (counter <= 60) {
                if (counter % 3 == 0) {
                    newZombie = mLogic.randomZombie(4);
                }
            } else if (App.activeZombies.isEmpty()) {
                myGraphic.winScene(myStage);
                Zombie.gamefinished = true;
                zombieSpawnTimeLine.stop();
            }
            if (newZombie != null) {
                App.activeZombies.add(newZombie);
                App.gameGrid.addZombie(newZombie.getLane(), newZombie.getCol(), newZombie);
            }
            Iterator<Zombie> iterator = App.activeZombies.iterator();
            while (iterator.hasNext()) {
                Zombie zombie = iterator.next();
                if (!Zombie.gamefinished) {
                    zombie.update(myStage);
                }
                if (!zombie.isAlive()) {
                    iterator.remove();
                }
            }
        }));
        zombieSpawnTimeLine.setCycleCount(Animation.INDEFINITE);
        zombieSpawnTimeLine.play();
    }

    public static void MultiplayerSpawnZombie(Stage myStage, MultiplayerLogic mpLogic) {
        Graphic myGraphic = new Graphic();
        Logic mLogic = new Logic();
        Random random = new Random();
        zombieSpawnTimeLine = new Timeline(new KeyFrame(Duration.seconds(0.5), ev -> {
            counter += 0.5;
            Zombie newZombie = null;

            if (mpLogic.isHost()) {
                if (counter <= 60) {
                    if (counter % 3 == 0) {
                        newZombie = mLogic.randomZombie(4);
                        if (newZombie != null) {
                            ZombieInfo zombieInfo = new ZombieInfo(getZombieType(newZombie), newZombie.getLane());
                            mpLogic.sendZombieInfo(zombieInfo);
                            App.activeZombies.add(newZombie);
                            App.gameGrid.addZombie(newZombie.getLane(), newZombie.getCol(), newZombie);
                        }
                    }
                } else if (App.activeZombies.isEmpty()) {
                    myGraphic.winScene(myStage);
                    mpLogic.sendGameResult(true); // ارسال پیام برد
                    Zombie.gamefinished = true;
                    zombieSpawnTimeLine.stop();
                    mpLogic.closeConnections();
                }
            } else { // کلاینت
                if (App.activeZombies.isEmpty() && counter > 60) {
                    myGraphic.winScene(myStage);
                    mpLogic.sendGameResult(true); // ارسال پیام برد از کلاینت به سرور
                    Zombie.gamefinished = true;
                    zombieSpawnTimeLine.stop();
                    mpLogic.closeConnections();
                }
            }
            Iterator<Zombie> iterator = App.activeZombies.iterator();
            while (iterator.hasNext()) {
                Zombie zombie = iterator.next();
                if (!Zombie.gamefinished) {
                    zombie.update(myStage);
                }
                if (!zombie.isAlive()) {
                    iterator.remove();
                }
            }
        }));

        zombieSpawnTimeLine.setCycleCount(Animation.INDEFINITE);
        zombieSpawnTimeLine.play();
    }

    public static void updateZombie(Stage myStage) {
        zombieSpawnTimeLine = new Timeline(new KeyFrame(Duration.seconds(0.5), ev -> {
            Iterator<Zombie> iterator = App.activeZombies.iterator();
            while (iterator.hasNext()) {
                Zombie zombie = iterator.next();
                if (!Zombie.gamefinished) {
                    zombie.update(myStage);
                }
                if (!zombie.isAlive()) {
                    iterator.remove();
                }
            }
        }));
        zombieSpawnTimeLine.setCycleCount(Animation.INDEFINITE);
        zombieSpawnTimeLine.play();
    }

    private static int getZombieType(Zombie zombie) {
        if (zombie instanceof ConeheadZombie) return 1;
        if (zombie instanceof BasicZombie) return 0;
        if (zombie instanceof ScreenDoorZombie) return 2;
        if (zombie instanceof ImpZombie) return 3;
        return 0;
    }
}
