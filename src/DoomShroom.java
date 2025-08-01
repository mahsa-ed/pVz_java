import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class DoomShroom extends BombPlants{
    private ImageView crater = new ImageView(new Image("file:images/crater.png"));
    //private Image exploImage = new Image("file:images/DoomExplosion.gif");

    public DoomShroom(){
        super(125,15,new Image("file:images/DoomShroom.gif"));
        crater.setMouseTransparent(true);
        crater.setFitHeight(65);
        crater.setFitWidth(65);
    }

    @Override
    public void explosion() {

        PauseTransition delay = new PauseTransition(Duration.seconds(1));
        PauseTransition delay2 = new PauseTransition(Duration.seconds(1));
        delay.setOnFinished(event -> {
            super.setDisplayImageView(new Image("file:images/DoomExplosion.gif"));
            delay2.play();
        });
        int startY = Math.max(0, row - 2);
        int startX = Math.max(0, col - 2);
        int endY = Math.min( 4, row + 2);
        int endX = Math.min(8, col + 2);
        delay2.setOnFinished(e -> {
            for (int i = startY; i <= endY; i++) {
                for (int j = startX; j <= endX; j++) {
                    for(Zombie zombie : App.activeZombies){
                        if (zombie.isZombie(i, j)) {
                            zombie.die();
                        }
                    }
                }
            }
            blockCell();
            die();
        });
        delay.play();
    }

    private void blockCell(){
        Cell cell = App.gameGrid.getCell(super.row , super.col);
        cell.setBlocked();
        App.grid.add(crater, super.col, super.row);
    }

}
