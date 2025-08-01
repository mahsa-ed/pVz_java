import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.application.Application;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import javafx.stage.Stage;

 public class BasicZombie extends Zombie{
      public BasicZombie(){
        super(5,8,new Image("file:images/normalzombieWalk.gif"), new Image("file:images/normalzombieAttack.gif"),
                new Image("file:images/normalBackward.gif"), new Image("file:images/normalBackEat.gif"));
      }
     public BasicZombie(int lane){
         super(5,8,new Image("file:images/normalzombieWalk.gif"), new Image("file:images/normalzombieAttack.gif"),
                 new Image("file:images/normalBackward.gif"), new Image("file:images/normalBackEat.gif"), lane);
     }
 }