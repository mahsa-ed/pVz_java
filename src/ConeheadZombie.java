import javafx.scene.image.Image;

public class ConeheadZombie extends Zombie{
    public ConeheadZombie(){
        super(7,8,new Image("file:images/ConeheadWalk.gif"), new Image("file:images/ConeheadAttack.gif"),
                new Image("file:images/ConeheadBackward.gif"), new Image("file:images/ConeheadBackEat.gif"));
    }

    public ConeheadZombie(int lane){
        super(7,8,new Image("file:images/ConeheadWalk.gif"), new Image("file:images/ConeheadAttack.gif"),
                new Image("file:images/ConeheadBackward.gif"), new Image("file:images/ConeheadBackEat.gif"), lane);
    }
}
