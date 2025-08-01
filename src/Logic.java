import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.animation.KeyFrame;
import javafx.animation.Animation;
import javafx.util.Duration;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import javafx.scene.control.ScrollPane;


public class Logic {
//    public static Timeline zombieSpawnTimeLine;
//    public static double   counter=0;
    public static ArrayList <Plantern> activePlanterns = new ArrayList<>();
    public static ArrayList <Blover> activeBlovers = new ArrayList<>();
    public static ArrayList <Grave> activeGraves = new ArrayList<>();
    
    public Logic() {
        
    }
    
    public void setUpRandomSun() {
        Timeline RandomSuninMap = new Timeline(new KeyFrame(Duration.seconds(15), e -> {
            Sun randomSun = new Sun();
        }));
        RandomSuninMap.setCycleCount(Animation.INDEFINITE);
        RandomSuninMap.play();
    }
    
    public void setUpRandomGrave(int number){
        Random rand = new Random();
        for(int i = 0; i < number;){
            boolean exists = false;
            int col = rand.nextInt(6) +3; //3-8
            int row = rand.nextInt(5); //0-4
            for(Grave g: activeGraves){
                if (g.getGraveCol()==col && g.getGraveRow()==row) exists = true;
            }
            if(!exists){
                Grave newGrave = new Grave(row,col);
                activeGraves.add(newGrave);
                i++;
            }
        }
    }
    

    public Zombie randomZombie(int size) {
        Random random = new Random();
        int rand = random.nextInt(size);
        Zombie newZombie;
        if (rand == 0) {
            newZombie = new BasicZombie();
        } else if (rand == 1) {
            newZombie = new ConeheadZombie();
        } else if (rand == 2) {
            newZombie = new ScreenDoorZombie();
        } else {
            newZombie = new ImpZombie();
        }
        return newZombie;
    }

    public Zombie randomZombie(int size, int lane) {

        Random random = new Random();
        int rand = random.nextInt(size);
        Zombie newZombie;
        if (rand == 0) {
            newZombie = new BasicZombie(lane);
        } else if (rand == 1) {
            newZombie = new ConeheadZombie(lane);
        } else if (rand == 2) {
            newZombie = new ScreenDoorZombie(lane);
        } else {
            newZombie = new ImpZombie(lane);
        }
        return newZombie;
    }

    public void choosecardLogic(HBox hBox1, HBox hBox2 ,HBox hBox3,HBox hBox4){
        SetImages myImages = new SetImages();
        ImageView[] cardimages = myImages.CardplantsImage();
        
        Set<ImageView> selectedCards = new HashSet<>();  // لیست کارت‌های انتخاب‌شده
        
        for (int i = 0; i < 4; i++) {
            final int r = i;
            ImageView card1 = cardimages[r];
            ImageView card2 = cardimages[r + 4];
            ImageView card3 = cardimages[r+8];
            ImageView card4 = cardimages[r+12];
            
            
            
            hBox1.getChildren().addAll(card1);
            hBox2.getChildren().addAll(card2);
            hBox3.getChildren().addAll(card3);
            hBox4.getChildren().addAll(card4);
            

            
            card1.setOnMouseClicked(e -> {
                if (selectedCards.contains(card1)) {
                    selectedCards.remove(card1);
                    card1.setOpacity(1.0);                   // لغو انتخاب
                    App.choosedCard[r]=false;
                } else if (selectedCards.size() < 6) {
                    selectedCards.add(card1);
                    card1.setOpacity(0.5); // انتخاب
                    App.choosedCard[r]=true;
                }
            });
            
            card2.setOnMouseClicked(e -> {
                if (selectedCards.contains(card2)) {
                    selectedCards.remove(card2);
                    card2.setOpacity(1.0);
                    App.choosedCard[r+4]=false;
                    
                } else if (selectedCards.size() < 6) {
                    selectedCards.add(card2);
                    card2.setOpacity(0.5);
                    App.choosedCard[r+4]=true;
                    
                }
            });

            card3.setOnMouseClicked(e -> {
                if (selectedCards.contains(card3)) {
                    selectedCards.remove(card3);
                    card3.setOpacity(1.0);                   // لغو انتخاب
                    App.choosedCard[r+8]=false;
                } else if (selectedCards.size() < 6) {
                    selectedCards.add(card3);
                    card3.setOpacity(0.5); // انتخاب
                    App.choosedCard[r+8]=true;
                }
            });

            card4.setOnMouseClicked(e -> {
                if (selectedCards.contains(card4)) {
                    selectedCards.remove(card4);
                    card4.setOpacity(1.0);                   // لغو انتخاب
                    App.choosedCard[r+12]=false;
                } else if (selectedCards.size() < 6) {
                    selectedCards.add(card4);
                    card4.setOpacity(0.5); // انتخاب
                    App.choosedCard[r+12]=true;
                }
            });

        }
    }

    public void setNewgameButton(Button newgameButton ,Stage mystage,Scene chooseCardScene) {
        newgameButton.setOnAction(e -> {
            mystage.setScene(chooseCardScene);
        });
    }

    public void setUpBackbutton(Button Back,Stage mystage,Scene startScene){
        Back.setOnMouseClicked(e->{
            mystage.setScene(startScene);
        });
    }

    public void setUpDayorNightBack(Button pback,Stage mystage,Scene dayornight ){
        pback.setOnMouseClicked(e->{
            if(Graphic.nightMode){
                Graphic.nightMode=false;
            }
            mystage.setScene(dayornight);
        });
    }


}






// public void setUpVboxCards(VBox vbox ,ImageView plantCards[],ImageView selectedPlantCard1 ,Timeline revealTimeline1){
    //     final ImageView[] selectedPlantCard = new ImageView[1];
    //     final Timeline[]  revealTimeline=new Timeline[1];
    //     revealTimeline[0]=revealTimeline1;
    //     selectedPlantCard[0] = selectedPlantCard1;
    //     for (int i = 0; i < 8; i++) {
        //         vbox.getChildren().add(plantCards[i]);
        //         final int cardIndex = i; // ایندکس کارت
        
        //         plantCards[i].setOnMouseClicked(event -> {
            //             selectedPlantCard[0] = plantCards[cardIndex]; // نگهداشتن مرجع کارت انتخاب شده
            
            //             // انیمیشن reveal کارت
            //             double w = selectedPlantCard[0].getBoundsInLocal().getWidth();
            //             double h = selectedPlantCard[0].getBoundsInLocal().getHeight();
            //             Rectangle clip = new Rectangle(0, 0, 0, h);
            //             selectedPlantCard[0].setClip(clip);
            //             clip.setLayoutX(w);
            //             clip.setWidth(0);
            
            //             revealTimeline[0] = new Timeline(
                //                 new KeyFrame(Duration.ZERO,
                //                 new KeyValue(clip.layoutXProperty(), w),
                //                 new KeyValue(clip.widthProperty(), 0)
                //                 ),
                //                 new KeyFrame(Duration.seconds(0.5), // زمان انیمیشن را کوتاه کنید (قبلاً 4 ثانیه بود)
                //                 new KeyValue(clip.layoutXProperty(), 0),
                //                 new KeyValue(clip.widthProperty(), w)
                //                 )
                //                 );
                
                //                 revealTimeline[0].setOnFinished(e -> {
                    //                     if (selectedPlantCard[0] != null) {
                        //                         selectedPlantCard[0].setClip(null); // پس از اتمام انیمیشن، clip را حذف می‌کنیم
                        //                     }
                        //                 });
                        //                 revealTimeline[0].play(); // انیمیشن را اینجا اجرا کنید
                        //             });
                        //         }
                        
                        
                        
                        
                        
                        
