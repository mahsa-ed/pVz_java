import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class IceShroom extends BombPlants{

    public IceShroom() {
        super(75, 12,new Image("file:images/IceShroom.gif"));
    }

    @Override
    public void explosion(){
        PauseTransition delay = new PauseTransition(Duration.seconds(4));
        delay.setOnFinished(e -> {
            ZombieSpawner.zombieSpawnTimeLine.play();
            super.die();
        });
        ZombieSpawner.zombieSpawnTimeLine.pause();
        delay.play();
    }
}
