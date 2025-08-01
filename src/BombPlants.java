import javafx.animation.KeyFrame;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public abstract class BombPlants extends Plants {
    public BombPlants(int price, int rechargeTime,Image displayImageView){
        super(price,4,rechargeTime,displayImageView);
    }

    public abstract void explosion();

}
