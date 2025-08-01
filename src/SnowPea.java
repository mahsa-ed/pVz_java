import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class SnowPea extends Shooter {
    private ImageView bulletImage;

    public SnowPea() {
        super(175,13, new Image("file:images/SnowPea.gif"),0.5);
        
        this.bulletImage =  new ImageView(new Image("file:images/SnowBullet.png"));
    }

    @Override
    public void attack(){
        super.startShooting(bulletImage, Duration.seconds(1));
        //super.startBullet(bulletImage, row, col);
    }

    public ImageView getBulletImage() {
        return bulletImage;
    }
}

