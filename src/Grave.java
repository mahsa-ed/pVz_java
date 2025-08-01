import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;

import java.util.Random;

public class Grave {
    private int row;
    private int col;
    private ImageView graveView = new ImageView();
    private Image graveImage1 = new Image("file:images/grave1.png");
    private Image graveImage2 = new Image("file:images/grave.png");
    private Cell cell;
    private boolean active;

    public Grave(int row, int col){
        this.row = row;
        this.col = col;
        this.active = true;
        Random rand = new Random();
        int temp = rand.nextInt(2);{
            if (temp==0)
                graveView.setImage(graveImage1);
            else graveView.setImage(graveImage2);
        }
        graveView.setMouseTransparent(true);
        graveView.setFitWidth(60);
        graveView.setFitHeight(60);
        this.cell = App.gameGrid.getCell(row , col);
        cell.setIsGrave(true);
        cell.setGrave(this);
        App.grid.add(graveView, col, row);
    }

    public void realiveZombie(Logic log){
        if(this.active){
            Zombie zombie = log.randomZombie(4, row);
            zombie.setX(col);
            App.activeZombies.add(zombie);
            destroyGrave();
        }
    }

    public void destroyGrave(){
        cell.setIsGrave(false);
        cell.setGrave(null);
        App.grid.getChildren().remove(graveView);
        this.active = false;
//        Logic.activeGraves.remove(this);
    }

    public int getGraveRow(){return this.row;}
    public int getGraveCol(){return this.col;}
}
