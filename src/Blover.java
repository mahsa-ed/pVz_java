import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.util.Duration;

public class Blover extends FogPlants{
    public Blover() {
        super(100, 12,new Image("file:images/Blover.gif"));
        Logic.activeBlovers.add(this);
    }

    public void deleteFog(){
        if(fog!=null)
            fog.removeAllFog();
        PauseTransition pause = new PauseTransition(Duration.seconds(5));
        pause.setOnFinished(event -> {
            //Graphic.fog.addAllFog();
            die();
        });
        pause.play();
    }
    @Override
    public void die(){
        super.die();
        Logic.activeBlovers.remove(this);
        if(fog!=null && Logic.activeBlovers.isEmpty()){
            fog.addAllFog();
            for(Plantern p:Logic.activePlanterns){
                p.deleteFog();
            }
        }
    }
}
