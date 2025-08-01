import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.BoundingBox;
import javafx.geometry.Bounds;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.Iterator;

public class PuffShroom extends Shooter {
    private ImageView bulletImage;

    public PuffShroom(){
        super(0,4, new Image("file:images/PuffShroom.gif"),1);

        this.bulletImage = new ImageView(new Image("file:images/ShroomBullet.gif"));
    }

    @Override
    public void attack(){
        super.startShooting(bulletImage, Duration.seconds(1));
    }

    @Override
    public void startBullet(ImageView bulletImage) {
        if (bulletImage == null || bulletImage.getImage() == null) {
            return;
        }
        double plantX = 226 + (col * 70);
        double plantY = 295 + (row * 70);
        double startX = plantX + 50;
        double startY = plantY + 35; // در ارتفاع مناسب

        Bullet bullet = new Bullet(bulletImage.getImage(), startX, startY);
        gamePane.getChildren().add(bullet.getView());
        activeBullets.add(bullet);
    }

    @Override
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
                        zombie.changeSpeed(1);
                        gamePane.getChildren().remove(bullet.getView());
                        iterator.remove();
                        break;
                    }
                }
            }
            if (bullet.isOutOfBounds(550 + col*70)) { //226 + col*70 + 5*70
                gamePane.getChildren().remove(bullet.getView());
                iterator.remove();
            }
        }
    }

    @Override
    public void startShooting(Duration interval, Runnable shootingAction) {
        if (shootingTimeline != null) {
            shootingTimeline.stop();
        }
        shootingTimeline = new Timeline(new KeyFrame(interval, ev -> {
            for (Zombie zombie: App.activeZombies){
                if (zombie.getLane() == row && zombie.getCol()>= col && zombie.getCol() <=(col+4) && zombie.getCol() < App.COLS){
                    shootingAction.run();
                    break;
                }
            }
        }));
        shootingTimeline.setCycleCount(Animation.INDEFINITE);
        shootingTimeline.play();
    }

    public ImageView getBulletImage() {
        return bulletImage;
    }
}