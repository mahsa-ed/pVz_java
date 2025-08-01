import javafx.animation.Timeline;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.image.Image;


public abstract class Plants {
    private ImageView displayImageView;
    protected int price;
    protected int HP;
    protected int rechargeTime;
    protected int time = 0;
    protected Timeline timeline;
    protected int row;
    protected int col;
    

    public Plants(int price, int HP, int rechargeTime, Image displayImageView) {
        this.displayImageView = new ImageView(displayImageView); // ImageView در اینجا مقداردهی اولیه می‌شود
        this.displayImageView.setFitWidth(70); // تنظیمات اندازه و تناسب برای همه گیاهان
        this.displayImageView.setFitHeight(70);
        this.displayImageView.setPreserveRatio(true);        
        this.price = price;
        this.HP = HP;
        this.rechargeTime = rechargeTime;
//        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> this.time++));
//        timeline.setCycleCount(Timeline.INDEFINITE);
//        timeline.play();
    }
    protected void die() {
        //timeline.stop();
        HP=0;
        if(displayImageView!=null){
            StackPane cellPane = (StackPane) App.getNodeByRowColumnIndex(row, col, App.grid);
        if (cellPane != null) {
            cellPane.getChildren().remove(displayImageView);
            //App.pane.getChildren().remove(displayImageView); ////+++
        }
        displayImageView = null; // null کردن مرجع تصویر
        }   
        App.gameGrid.removePlant(row, col); // حذف از مدل (GameGrid)
    }
   
    public ImageView getImageView() {
        return displayImageView;
    }
    public int getPrice() {
        return price;
    }

    public int getHP() {
        return HP;
    }
    public void takeDamage(int damage){
        this.HP-=damage;
        if(this.HP<=0){
            die();
        }
    }
    public int getRechargeTime() {
        return rechargeTime;
    }

    public int getTime() {
        return time;
    }

    public int getPlantRow(){
        return row;
    }

    public int getPlantCol(){
        return col;
    }

    public ImageView getDisplayImageView() {return displayImageView;}
    public void setDisplayImageView(Image newImage) {
        if (isAlive()){
            displayImageView.setImage(newImage);
        }

    }

    public void setPosition(int row, int col){
        this.row = row;
        this.col = col;
    }

    public boolean isAlive(){
        return this.HP>0;
    }

}
