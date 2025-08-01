import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.sql.Time;
import javafx.util.Duration;
import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.util.Duration;

public class CherryBomb extends BombPlants{
    public CherryBomb(){
        super(150,15,new Image("file:images/CherryBomb.gif"));
    }

    @Override
    public void explosion() {
        PauseTransition delay = new PauseTransition(Duration.seconds(2.5));
        int startY = Math.max(0, row - 1);
        int startX = Math.max(0, col - 1);
        int endY = Math.min( 4, row + 1);
        int endX = Math.min(8, col + 1);

        delay.setOnFinished(e -> {
            for (int i = startY; i <= endY; i++) {
                for (int j = startX; j <= endX; j++) {
                    for(Zombie zombie : App.activeZombies){
                        if (zombie.isZombie(i, j)) {
                            zombie.die();
                        }
                    }
                }
            }
            die();
        });

        delay.play();
    }

}