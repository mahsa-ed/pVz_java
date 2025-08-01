import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.sql.Time;
import javafx.util.Duration;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;


public class Defensive extends Plants {
    protected Image damagedStateImage;
    private final int FULLHP;

    public Defensive(int price, int HP, int rechargeTime,Image fullhealthImage,Image damagedStateImage) {
        super(price, HP, rechargeTime,fullhealthImage);
        this.FULLHP = HP;
        this.damagedStateImage = damagedStateImage;
    }

    @Override
    public void takeDamage(int damage) {
        super.HP-=damage;
        if (super.HP<= (FULLHP*0.5) && super.getImageView().getImage() != damagedStateImage){
            super.setDisplayImageView(damagedStateImage);
        }
        if(this.HP<=0){
            super.die();
        }
    }
}
