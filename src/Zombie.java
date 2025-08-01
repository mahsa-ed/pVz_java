    import javafx.animation.*;
    import javafx.scene.image.ImageView;
    import javafx.scene.image.Image;
    import javafx.util.Duration;

    import java.util.Random;
    import javafx.stage.Stage;

    public abstract class Zombie {
        private int HP;
        private double speed;
        private int attackPower=1;
        protected ImageView zombieImageView;
        private Image eatingImage;
        private Image walkingImage;
        private Image backwardImage;
        private Image backEatImage;
        private int lane;
        protected double layoutX;
        private boolean isEating =false;
        private boolean hypnotized = false;
        public static boolean gamefinished=false;

        public Zombie(int HP,int speed,Image walkingImage, Image eatingImage, Image backwardImage, Image backEatImage, int lane) {
            this.HP = HP;
            this.speed=speed;
            this.walkingImage = walkingImage;
            this.eatingImage = eatingImage;
            this.backwardImage = backwardImage ;
            this.backEatImage = backEatImage ;
            this.zombieImageView = new ImageView(walkingImage);
            this.zombieImageView.setFitWidth(100);
            this.zombieImageView.setFitHeight(100);
            this.zombieImageView.setPreserveRatio(true);
            this.lane = lane;
            this.layoutX = App.grid.getLayoutX() + (App.COLS*70);
            this.zombieImageView.setLayoutY(App.grid.getLayoutY() + (lane*70)-15);
            this.zombieImageView.setLayoutX(layoutX);
            App.pane.getChildren().add(this.zombieImageView);

        }
        public Zombie(int HP,int speed,Image walkingImage, Image eatingImage,Image backwardImage, Image backEatImage){
            this(HP,speed,walkingImage,eatingImage,backwardImage,backEatImage,new Random().nextInt(App.ROWS));
        }

        public void update(Stage mystage){
            if(!isAlive() || zombieImageView == null){
                return;
            }
            if (hypnotized){
                backward();
                return;
            }
            Zombie targetZombie = findHypnotizedZombie(!hypnotized);
            Plants targetPlant = App.gameGrid.getCell(lane,getCol()).getPlant();
            if(targetZombie != null){
                attackZombie(targetZombie);
            } else if (targetPlant != null){
                attackPlant(targetPlant);
            } else stopEating();
            if(!isEating && !hypnotized){
                layoutX-=speed;
                zombieImageView.setLayoutX(layoutX);
            }
            if (layoutX <= App.grid.getLayoutX()-30){
                Graphic myGraphic=new Graphic();
                myGraphic.loseScene(mystage);
                gamefinished=true;
            }
        }

        public void takeDamage(int damage){
            if(isAlive()){
                HP-=damage;
            }
            if (HP<=0){
                die();
            }
        }
        private void attackPlant(Plants targetplant){
            if(targetplant.isAlive()){
                startEating();
                if (targetplant instanceof HypnoShroom){
                    hypnotized=true;
                    stopEating();
                } else if (targetplant instanceof ScaredyShroom && ((ScaredyShroom)targetplant).isHidden()){
                    stopEating();
                    return;
                }
                targetplant.takeDamage(attackPower);
            } else stopEating();
        }

        private void attackZombie(Zombie targetZombie){
            if (targetZombie.isAlive()){
                startEating();
                targetZombie.takeDamage(this.attackPower);
            } else stopEating();
        }

        private void stopEating(){
            if(isEating){
                isEating = false;
                if(hypnotized){ zombieImageView.setImage(this.backwardImage);}
                 else zombieImageView.setImage(this.walkingImage);
            }
        }

        private void startEating(){
            if (!isEating) {
                isEating = true;
                if(hypnotized){ zombieImageView.setImage(this.backEatImage); }
                else zombieImageView.setImage(this.eatingImage);
            }
        }

        private void backward(){
            Zombie targetZombie= this.findHypnotizedZombie(!hypnotized);
            if (targetZombie != null){
                attackZombie(targetZombie);
            } else stopEating();
            if(!isEating){
                layoutX+=speed;
                zombieImageView.setLayoutX(layoutX);
            }
            if (layoutX >= App.grid.getLayoutX() + (App.COLS*70)){
                this.HP=0;
                App.pane.getChildren().remove(zombieImageView);
                App.gameGrid.removeZombie(lane,getCol());
                zombieImageView = null;
            }
        }

        protected void die(){
            PauseTransition pause = new PauseTransition(Duration.seconds(3));
            this.HP=0;
            zombieImageView.setImage(new Image("images/zombieDie.gif"));
            pause.setOnFinished(e -> {
                App.pane.getChildren().remove(zombieImageView);
                App.gameGrid.removeZombie(lane,getCol());
                zombieImageView = null;
            });
            pause.play();
        }

        public double getSpeed() { return speed; }
        public void setSpeed(double speed) { this.speed = speed; }
        public void changeSpeed(double changer) {
            this.speed = speed*changer;
        }

        public int getLane(){
            return lane;
        }

        public int getHP(){
            return HP;
        }

        public int getAttackPower(){
            return attackPower;
        }

        public double getX(){
            return layoutX;
        }
        public void setX(int col){
            this.layoutX = App.grid.getLayoutX() + (col*70);
            zombieImageView.setLayoutX(layoutX);

        }

        public int getCol(){
            int col = (int)((layoutX + 55 - App.grid.getLayoutX())/70);
            if(col<0){
                return 0;
            } if (col >= App.COLS){
                return App.COLS-1;
            }
            return col;
        }

        public boolean isHypnotized(){return hypnotized;}

        public ImageView getImageView(){
            return zombieImageView;
        }

        public boolean isAlive(){
            return HP>0;
        }

        public boolean isZombie(int row, int col){
            return (isAlive() && this.lane==row && col == this.getCol());
        }

        private Zombie findHypnotizedZombie(boolean isHypnotized){ //false: finad health zombie / true: find hypnotized zombie
            for(Zombie zombie : App.activeZombies){
                if (zombie !=this){
                    if (zombie.isHypnotized() ==isHypnotized && zombie.getLane()==this.lane &&  zombie.getCol()==this.getCol()){
                        return zombie;
                    }
                }
            }
            return null;
        }
    }