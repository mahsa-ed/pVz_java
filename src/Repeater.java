
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class Repeater extends Shooter {
    private ImageView bulletImage;

    public Repeater() {
        super(200, 13, new Image("file:images/repeater.gif"),1);
        this.bulletImage = new ImageView(new Image("file:images/pea.png"));
    }

    @Override
    public void attack() {
        super.startShooting(Duration.seconds(1), () -> {

            super.startBullet(bulletImage);
            double plantX = 226 + (col * 70) + 50;
            double plantY = 295 + (row * 70) + 13;
            Bullet secondBullet = new Bullet(bulletImage.getImage(), plantX + 50, plantY);
            App.pane.getChildren().add(secondBullet.getView());
            activeBullets.add(secondBullet);
        });
    }

    @Override
    protected void die() {
        super.die();
    }

    public ImageView getBulletImage() {return bulletImage;}
}
