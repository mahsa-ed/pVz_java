import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;



public class Jalapeno extends BombPlants{
//    private Image fireImage = new Image("file:images/JalapenoAttack.gif");
    public Jalapeno(){
        super(125,12,new Image("file:images/jalapeno.gif"));
    }

    @Override
    public void explosion() {
        PauseTransition delay = new PauseTransition(Duration.seconds(0.7));
        PauseTransition delay2 = new PauseTransition(Duration.seconds(1.3));
        delay.setOnFinished(event -> {
            super.setDisplayImageView(new Image("file:images/JalapenoAttack.gif"));
            delay2.play();
        });

        delay2.setOnFinished(e -> {
            for (Zombie zombie : App.activeZombies){
                if(zombie.isAlive() && zombie.getLane()== row){
                    //.println("Zombie at (" + row + ", "+ ") destroyed!");
                    zombie.die();
                }
            }
            die();
        });

        delay.play();
    }
}
