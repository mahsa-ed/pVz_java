import javafx.scene.image.Image;

public class ImpZombie extends Zombie{
    public ImpZombie(){
        super(3, 14, new Image("file:images/Impwalk.gif"), new Image("file:images/ImpAttack.gif"), new Image("file:images/ImpBackward.gif"), new Image("file:images/ImpBackEat.gif"));
        zombieImageView.setFitWidth(70);
        zombieImageView.setFitHeight(70);
    }

    public ImpZombie(int lane){
        super(3, 14, new Image("file:images/Impwalk.gif"), new Image("file:images/ImpAttack.gif"), new Image("file:images/ImpBackward.gif"), new Image("file:images/ImpBackEat.gif"), lane);
        zombieImageView.setFitWidth(70);
        zombieImageView.setFitHeight(70);
    }

    @Override
    public int getCol(){
        int col = (int)((layoutX + 40 - App.grid.getLayoutX())/70);
        if(col<0){
            return 0;
        } if (col >= App.COLS){
            return App.COLS-1;
        }
        return col;
    }
}
