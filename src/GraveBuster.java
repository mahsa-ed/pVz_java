import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class GraveBuster extends Plants{
    private Grave grave;
    public GraveBuster() {
        super(75, 4, 5,new Image("file:images/GraveBuster.gif"));
    }

    public void attackGrave(){
        PauseTransition pause = new PauseTransition(Duration.seconds(5));
        pause.setOnFinished(event -> {
          grave.destroyGrave();
          super.die();
        });
        pause.play();
    }

    public void setGrave(Grave grave){
        this.grave = grave;
    }
}
