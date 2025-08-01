import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;

public class Fog {
    private GridPane fogGridPane = new GridPane();
    private Image fogImage = new Image("file:images/Fog.png");
    private int startCol;

    public Fog(int startCol){
        this.startCol= startCol;
        Graphic graphic = new Graphic();
        graphic.setUPgrid(fogGridPane,false,10);
        fogGridPane.setMouseTransparent(true);
    }

    public void addAllFog(){
        for(int i =startCol; i<10; i++){
            for(int j=0; j<5; j++){
                ///
                ImageView temp = new ImageView(fogImage);
//                temp.setOpacity(0.95);
                temp.setFitHeight(95);
                temp.setFitWidth(100);
                GridPane.setRowIndex(temp, j); // صراحتاً ایندکس ردیف رو تنظیم کن
                GridPane.setColumnIndex(temp, i); // صراحتاً ایندکس ستون رو تنظیم کن
                fogGridPane.add(temp,i,j);
                ///
            }
        }
    }

    public void removeAllFog(){
        fogGridPane.getChildren().clear();
    }

    public void removeFog(int row, int col){
        for (Node node : fogGridPane.getChildren()){
            if(fogGridPane.getColumnIndex(node)==col && fogGridPane.getRowIndex(node)==row){
                fogGridPane.getChildren().remove(node);
                return;
            }
        }
    }


    public GridPane getFogGridPane() {return fogGridPane;}
}
