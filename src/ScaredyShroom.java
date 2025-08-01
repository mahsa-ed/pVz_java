import javafx.animation.AnimationTimer;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

public class ScaredyShroom extends Shooter{
    private ImageView bulletImage;
    private Image scaredImage;
    private Image normalImage;
    private boolean isScared = false;

    public ScaredyShroom(){
        super(25,6,new Image("file:images/ScaredyShroom.gif"),1);
        this.bulletImage = new ImageView(new Image("file:images/Puff.png"));
        this.scaredImage = new Image("file:images/ScaredyShroomCry.gif");
        this.normalImage =  new Image("file:images/ScaredyShroom.gif");
        setHiding();
    }

    @Override
    public void attack(){
        if (!isScared){
            super.startShooting(bulletImage, Duration.seconds(1));
        }
    }

    @Override
    public void startBullet(ImageView bulletImage) {
        if (bulletImage == null || bulletImage.getImage() == null) {
            return;
        }
        double plantX = 226 + (col * 70);
        double plantY = 295 + (row * 70);
        double startX = plantX + 50;
        double startY = plantY + 30; // در ارتفاع مناسب
        Bullet bullet = new Bullet(bulletImage.getImage(), startX, startY);
        gamePane.getChildren().add(bullet.getView());
        activeBullets.add(bullet);
    }

    private void setHiding(){
        AnimationTimer animationTimer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for(Zombie zombie: App.activeZombies){
                    if (zombie.getLane() == row && (zombie.getCol()==col || zombie.getCol() == (col+1))){
                        if (!isScared){
                            isScared = true;
                            setDisplayImageView(scaredImage);
                            stopShooting();
                            return;
                        } else return;
                    }
                }
                if(isScared){
                    isScared = false;
                    setDisplayImageView(normalImage);
                    attack();
                }
            }
        };
        animationTimer.start();
    }

    public ImageView getBulletImage() {
        return bulletImage;
    }

    public boolean isHidden() { return isScared; }

}
