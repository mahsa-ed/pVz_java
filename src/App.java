import java.util.ArrayList;
import javafx.animation.*;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;
import javafx.application.Application;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.util.Random;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;
import javafx.stage.Stage;

public class App extends Application {
    static GridPane grid = new GridPane();
    static GameGrid gameGrid;
    private static ImageView selectedPlantCard = null;
    static Pane pane = new Pane();
    static Pane topPane = new Pane();
    final static int ROWS = 5;
    final static int COLS = 9;
    private double counter = 0;
    static Timeline revealTimeline;
    Timeline RandomSuninMap;
    private static boolean shovelClicked = false;
    private static IntegerProperty sunScore = new SimpleIntegerProperty(10000);
    public static ArrayList<Zombie> activeZombies = new ArrayList<>();
    private ArrayList<Bullet> activeBullet = new ArrayList<>();
    public static ImageView[] plantCards;
    public static ImageView[] LockplantCards;
    public static boolean[] choosedCard = new boolean[16];
    private static MultiplayerLogic mpLogic;
    private static Logic myLogic;

    public static void setMultiplayerLogic(MultiplayerLogic logic) {
        mpLogic = logic;
    }

    public static MultiplayerLogic getMultiplayerLogic() {
        return mpLogic;
    }

    public static void setLogic(Logic logic) {
        myLogic = logic;
    }

    public static Logic getLogic() {
        return myLogic;
    }

    public static void addSun(int amount) {
        sunScore.set(sunScore.get() + amount);
    }

    public int getSunScore() {
        return sunScore.get();
    }

    @Override
    public void start(Stage stage) {
        Graphic myGraphic = new Graphic();
        SetImages setImages = new SetImages();
        myLogic = new Logic();
        setLogic(myLogic);
        gameGrid = new GameGrid(ROWS, COLS);
        myGraphic.setUPgrid(grid, true, COLS);

        ImageView background = new ImageView();
        myGraphic.setUPbackgroundImage(background);

        Random random = new Random();
        Label sunScoreLabel = myGraphic.setUpSunscoreLable(sunScore);
        ImageView shavel = myGraphic.setUpShavel();
        shavel.setOnMouseClicked(e -> {
            handleClick("shovel", null, null);
        });
        ImageView scoreBox = myGraphic.setUpscoreBox();

        VBox vbox = new VBox();
        VBox nightVBox = new VBox();
        plantCards = setImages.CardplantsImage();
        LockplantCards = setImages.LockCardplantsImage();

        for (int i = 0; i < COLS; i++) {
            for (int j = 0; j < ROWS; j++) {
                final int c = i;
                final int r = j;
                StackPane stack = new StackPane();
                stack.setPrefSize(70, 70);
                stack.setOnMouseClicked(event -> {
                    handleClick("grid", gameGrid.getCell(r, c).getPlant(), null);
                    if (selectedPlantCard != null) {
                        ImageView currentCard = selectedPlantCard;
                        selectedPlantCard.setOpacity(1);
                        Planting plantingLogic = new Planting();
                        Plants plantToPlace = plantingLogic.planting(getPlantIndexFromCard(selectedPlantCard), sunScore.get());
                        selectedPlantCard = null;
                        if (plantToPlace != null) {
                            if (gameGrid.addPlant(r, c, plantToPlace)) {
                                ImageView plantImageView = plantToPlace.getImageView();
                                stack.getChildren().add(plantImageView);
                                sunScore.set(sunScore.get() - plantToPlace.getPrice());
                                plantToPlace.setPosition(r, c);
                                if (plantToPlace instanceof Shooter) {
                                    Shooter shooter = (Shooter) plantToPlace;
                                    shooter.attack();
                                } else if (plantToPlace instanceof Sunflower) {
                                    Sunflower sun = (Sunflower) plantToPlace;
                                    sun.generateSun();
                                } else if (plantToPlace instanceof BombPlants) {
                                    BombPlants bomb = (BombPlants) plantToPlace;
                                    bomb.explosion();
                                } else if (plantToPlace instanceof FogPlants) {
                                    FogPlants fogPlant = (FogPlants) plantToPlace;
                                    fogPlant.deleteFog();
                                } else if (plantToPlace instanceof GraveBuster) {
                                    GraveBuster graveBuster = (GraveBuster) plantToPlace;
                                    graveBuster.attackGrave();
                                }

                                currentCard.setDisable(true);
                                double w = currentCard.getBoundsInLocal().getWidth();
                                double h = currentCard.getBoundsInLocal().getHeight();
                                Rectangle clip = new Rectangle(0, 0, 0, h);
                                currentCard.setClip(clip);
                                clip.setLayoutX(w);
                                clip.setWidth(0);
                                revealTimeline = new Timeline(
                                        new KeyFrame(Duration.ZERO,
                                                new KeyValue(clip.layoutXProperty(), w),
                                                new KeyValue(clip.widthProperty(), 0)
                                        ),
                                        new KeyFrame(Duration.seconds(plantToPlace.getRechargeTime()),
                                                new KeyValue(clip.layoutXProperty(), 0),
                                                new KeyValue(clip.widthProperty(), w)
                                        )
                                );
                                revealTimeline.setOnFinished(e -> {
                                    currentCard.setClip(null);
                                    currentCard.setDisable(false);
                                    if (selectedPlantCard == currentCard) {
                                        selectedPlantCard = null;
                                    }
                                });
                                revealTimeline.play();
                            }
                        }
                    }
                });
                grid.add(stack, c, r);
            }
        }

        myGraphic.setUPDayvbox(vbox);
        myGraphic.setUPNightvbox(nightVBox);
        pane.getChildren().addAll(background, scoreBox, grid, vbox, nightVBox, sunScoreLabel, shavel);
        Button submit = new Button();
        Button pBack = new Button();
        Scene choosecard = myGraphic.setUpchooseCard(submit, pBack);
        topPane.getChildren().add(pane);
        Scene chooseDayORNight = myGraphic.setUpchooseDayORNight(stage, choosecard, background);
        Scene startScene = myGraphic.setUpStartpageScene(stage, chooseDayORNight, chooseDayORNight);
        myGraphic.setUpsubmitAction(submit, stage, new Scene(topPane, 1000, 700), vbox, nightVBox);
        myLogic.setUpBackbutton(myGraphic.Back, stage, startScene);
        myLogic.setUpBackbutton(myGraphic.Back2, stage, startScene);
        myLogic.setUpDayorNightBack(pBack, stage, chooseDayORNight);

        stage.setTitle("Plants vs Zombies");
        stage.setScene(startScene);
        stage.show();
    }

    private static int getPlantIndexFromCard(ImageView card) {
        for (int i = 0; i < plantCards.length; i++) {
            if (plantCards[i] == card) {
                return i;
            }
        }
        return -1;
    }

    public static Node getNodeByRowColumnIndex(final int row, final int column, GridPane gridPane) {
        for (Node node : gridPane.getChildren()) {
            Integer rowIndex = GridPane.getRowIndex(node);
            Integer colIndex = GridPane.getColumnIndex(node);
            if (rowIndex == null) rowIndex = 0;
            if (colIndex == null) colIndex = 0;
            if (rowIndex == row && colIndex == column) {
                return node;
            }
        }
        return null;
    }

    public static void handleClick(String clickName, Plants removePlant, ImageView card) {
        if (clickName.equals("shovel")) {
            shovelClicked = true;
        } else if (clickName.equals("grid") && shovelClicked) {
            if (removePlant != null) {
                removePlant.die();
            }
            shovelClicked = false;
        } else if (clickName.equals("card") && card != null) {
            for (ImageView plantCard : plantCards) {
                plantCard.setOpacity(1);
            }
            selectedPlantCard = card;
            selectedPlantCard.setOpacity(0.5);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}