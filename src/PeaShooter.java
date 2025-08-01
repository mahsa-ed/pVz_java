
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class PeaShooter extends Shooter {
    
    private ImageView bulletImage;

    public PeaShooter(){
        super(100,8,new Image("file:images/peashooter.gif"),1);

        this.bulletImage = new ImageView(new Image("file:images/pea.png"));
    }

    @Override
    public void attack(){
        super.startShooting(bulletImage, Duration.seconds(1));
    }
    public ImageView getBulletImage() {
        return bulletImage;
    }
}