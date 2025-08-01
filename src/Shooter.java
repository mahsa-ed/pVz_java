import javafx.animation.Animation;
import javafx.animation.AnimationTimer;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javafx.geometry.BoundingBox;


public abstract class Shooter extends Plants {
    protected Pane gamePane = App.pane;
    protected List<Bullet> activeBullets = new ArrayList<>();
    protected Timeline shootingTimeline;
    private double speedZombieChanger;

    public Shooter(int price, int rechargeTime, Image plantImage,double speedZombieChanger) {
        super(price, 4, rechargeTime, plantImage);
        this.speedZombieChanger=speedZombieChanger;
        setupBulletUpdateLoop();
    }


    public void startBullet(ImageView bulletImage) {
        if (bulletImage == null || bulletImage.getImage() == null) {
            return;
        }
        double plantX = 226 + (col * 70);
        double plantY = 295 + (row * 70);
        double startX = plantX + 50; // کمی جلوتر از گیاه
        double startY = plantY + 13; // در ارتفاع مناسب

        Bullet bullet = new Bullet(bulletImage.getImage(), startX, startY);
        gamePane.getChildren().add(bullet.getView());
        activeBullets.add(bullet);
    }

    public void startShooting(Duration interval, Runnable shootingAction) {
        if (shootingTimeline != null) {
            shootingTimeline.stop();
        }
        shootingTimeline = new Timeline(new KeyFrame(interval, ev -> {
            for (Zombie zombie: App.activeZombies){
                if (zombie.getLane() == row && zombie.getCol()>= col){
                    shootingAction.run();
                    break;
                }
            }
        }));
        shootingTimeline.setCycleCount(Animation.INDEFINITE);
        shootingTimeline.play();
    }

    public void startShooting(ImageView bulletImage, Duration interval) {
        startShooting(interval, () -> startBullet(bulletImage));
    }

    public void stopShooting() {
        if (shootingTimeline != null) {
            shootingTimeline.stop();
        }
    }

    private void setupBulletUpdateLoop() {
        AnimationTimer gameLoop = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateBullets();
            }
        };
        gameLoop.start();
    }

    protected void updateBullets() {
        Iterator<Bullet> iterator = activeBullets.iterator();
        while (iterator.hasNext()) {
            Bullet bullet = iterator.next();
            bullet.move();
            for (Zombie zombie : App.activeZombies) {
                if (zombie.isAlive()) {
                    Bounds zombieBounds = zombie.getImageView().getBoundsInParent();
                    Bounds adjustedZombieBounds = new BoundingBox(
                            zombieBounds.getMinX() + 30, // 10 پیکسل به چپ (داخل زامبی)
                            zombieBounds.getMinY(),
                            zombieBounds.getWidth() - 10, // عرض رو کم می‌کنیم تا جعبه کوچیک‌تر بشه
                            zombieBounds.getHeight()
                    );

                    if (zombie.isAlive() && zombie.getLane() == row && bullet.getView().getBoundsInParent().intersects(adjustedZombieBounds)) {
                        zombie.takeDamage(1);
                        zombie.changeSpeed(speedZombieChanger);
                        gamePane.getChildren().remove(bullet.getView());
                        iterator.remove();
                        break;
                    }

                }
            }
            if (activeBullets.contains(bullet)) {
                if (bullet.isOutOfBounds(App.grid.getLayoutX() + App.grid.getWidth())) { // عرض GridPane را در نظر بگیرید
                    gamePane.getChildren().remove(bullet.getView());
                    iterator.remove();
                }
            }
        }
    }

    public abstract void attack();
     @Override
    protected void die() {
        super.die();
        stopShooting();
        for (Bullet bullet : activeBullets) {
            gamePane.getChildren().remove(bullet.getView());
        }
        activeBullets.clear(); 
    }
    
}