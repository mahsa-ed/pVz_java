import javafx.scene.image.Image;

public class ScreenDoorZombie extends Zombie {
    public ScreenDoorZombie(){
        super(10,8,new Image("file:images/doorWalk.gif"),new Image("file:images/doorAttack.gif"),
                new Image("file:images/doorBackward.gif"), new Image("file:images/doorBackEat.gif"));
    }

    public ScreenDoorZombie(int lane){
        super(10,8,new Image("file:images/doorWalk.gif"),new Image("file:images/doorAttack.gif"),
                new Image("file:images/doorBackward.gif"), new Image("file:images/doorBackEat.gif"), lane);
    }
}
