
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class Sunflower extends Plants {

    private Timeline sunTimeline;

    public Sunflower() {
        super(50, 4, 5,new Image("file:images/sunflower.gif")); // قیمت: 50، جان: 5، زمان بازشارژ: 5 ثانیه (می‌توانید تغییر دهید)
    }

    public void generateSun(){
        sunTimeline = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
            // do ta metod toye app bayad ezafe beshan
            // appInstance.addSun(25); // 25 امتیاز خورشید اضافه کند
            Sun mysun = new Sun(row,col);
          //  //.println("Sunflower generated 25 sun. Current sun: " + appInstance.getSunScore());
        }));
        sunTimeline.setCycleCount(Timeline.INDEFINITE);
        sunTimeline.play();
    }

    @Override
    public void die(){
        super.die();
        sunTimeline.stop();
    }

}