import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.RowConstraints;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.io.IOException;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.beans.property.IntegerProperty;
import javafx.scene.control.ScrollPane;
import javafx.application.Platform;

public class Graphic {
    public Button Back = new Button("Back");
    public Button Back2 = new Button("Back");
    public static boolean nightMode = false;
    public static Fog fog = null;

    public Graphic() {
    }

    public void setUPgrid(GridPane grid, boolean setCss, int colSize) {
        grid.setLayoutX(226);
        grid.setLayoutY(295);
        grid.setPrefSize(70 * colSize, 350);
        if (setCss) {
            grid.setStyle("-fx-border-color: black; -fx-border-width: 3px;");
        }

        for (int i = 0; i < colSize; i++) {
            ColumnConstraints col = new ColumnConstraints(70);
            grid.getColumnConstraints().add(col);
        }
        for (int j = 0; j < 5; j++) {
            RowConstraints row = new RowConstraints(70);
            grid.getRowConstraints().add(row);
        }
    }

    public void setUPbackgroundImage(ImageView background) {
        background.setFitHeight(700);
        background.setFitWidth(1000);
    }

    public void setUPDayvbox(VBox vbox) {
        vbox.setStyle("-fx-border-color: black;-fx-border-width:3.5;");
        vbox.setLayoutX(10);
        vbox.setLayoutY(150);
    }

    public void setUPNightvbox(VBox nightVBox) {
        nightVBox.setStyle("-fx-border-color: black;-fx-border-width:3.5;");
        nightVBox.setLayoutX(100);
        nightVBox.setLayoutY(150);
    }

    public ImageView setUpscoreBox() {
        ImageView scoreBox = new ImageView(new Image("file:images/ScoreBox.png"));
        scoreBox.setLayoutX(50);
        scoreBox.setLayoutY(50);
        scoreBox.setFitHeight(75);
        return scoreBox;
    }

    public ImageView setUpShavel() {
        ImageView shavel = new ImageView(new Image("file:images/Shovel.png"));
        shavel.setFitWidth(100);
        shavel.setFitHeight(50);
        shavel.setLayoutX(155);
        shavel.setLayoutY(60);
        return shavel;
    }

    public Label setUpSunscoreLable(IntegerProperty sunScore) {
        Label sunScoreLabel = new Label();
        sunScoreLabel.textProperty().bind(sunScore.asString("%d"));
        sunScoreLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: black; -fx-font-weight: bold;");
        sunScoreLabel.setLayoutX(75);
        sunScoreLabel.setLayoutY(100);
        return sunScoreLabel;
    }

    public ImageView setUPBackgroundStartPage() {
        ImageView FirstBackground = new ImageView(new Image("file:images/FirstBackground.png"));
        FirstBackground.setFitHeight(700);
        FirstBackground.setFitWidth(1000);
        return FirstBackground;
    }

    public Scene SingleplayerStartScene(Stage mystage, Scene chooseCardScene) {
        Logic mLogic = App.getLogic();
        Pane mPane = new Pane();
        ImageView myImageView = new ImageView(new Image("file:images/secondBack.jpg"));
        Label mLabel = new Label("Single Player Mode :");
        mLabel.setStyle("-fx-font-family: Constantia Bold ; -fx-font-size:50px;-fx-font-weight: bold");
        mLabel.setLayoutX(50);
        mLabel.setLayoutY(150);
        myImageView.setFitHeight(700);
        myImageView.setFitWidth(1000);
        Button newgameButton = new Button("New game");
        newgameButton.setPrefSize(350, 80);
        newgameButton.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:35px;-fx-font-weight: bold;-fx-background-color:rgb(3, 240, 229); -fx-border-width:3px;-fx-border-color: rgb(2, 107, 102)");
        mLogic.setNewgameButton(newgameButton, mystage, chooseCardScene);
        Button continueButton = new Button("Continue game");
        continueButton.setPrefSize(350, 80);
        continueButton.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:35px;-fx-font-weight: bold;-fx-background-color:rgb(7, 192, 17);-fx-border-width:3px;-fx-border-color: rgb(2, 106, 7)");

        Back.setPrefSize(350, 80);
        Back.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:35px;-fx-font-weight: bold ;-fx-background-color:rgb(184, 36, 36);-fx-border-width:3px;-fx-border-color: rgb(109, 12, 12)");
        VBox vBox = new VBox(30);
        vBox.getChildren().addAll(newgameButton, continueButton, Back);
        vBox.setLayoutX(550);
        vBox.setLayoutY(275);
        mPane.getChildren().addAll(myImageView, vBox, mLabel);
        Scene singlePlayerScene = new Scene(mPane, 1000, 700);
        return singlePlayerScene;
    }

    public Scene MultiplayerStartScene(Stage myStage, Scene chooseCardScene, Scene dayNightSelectScene) {
        Logic mLogic = App.getLogic();
        Pane mPane = new Pane();
        ImageView myImageView = new ImageView(new Image("file:images/secondBack.jpg"));
        Label mLabel = new Label("Multi Player Mode :");
        mLabel.setStyle("-fx-font-family: Constantia Bold ; -fx-font-size:50px;-fx-font-weight: bold");
        mLabel.setLayoutX(50);
        mLabel.setLayoutY(150);
        myImageView.setFitHeight(700);
        myImageView.setFitWidth(1000);

        Label ipLabel = new Label("Initializing...");
        ipLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: blue; -fx-font-weight: bold;");
        ipLabel.setLayoutX(100);
        ipLabel.setLayoutY(500);

        Label statusLabel = new Label();
        statusLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: green; -fx-font-weight: bold;");
        statusLabel.setLayoutX(100);
        statusLabel.setLayoutY(550);

        Button continueButton = new Button("Continue");
        continueButton.setPrefSize(150, 50);
        continueButton.setStyle("-fx-font-size: 18px; -fx-background-color: rgb(29, 233, 36); -fx-border-width: 2px; -fx-border-color: black;");
        continueButton.setLayoutX(400);
        continueButton.setLayoutY(600);
        continueButton.setVisible(false);

        Button hostButton = new Button("Host");
        hostButton.setPrefSize(350, 80);
        hostButton.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:35px;-fx-font-weight: bold;-fx-background-color:rgb(242, 255, 0); -fx-border-width:3px;-fx-border-color: rgb(0, 0, 0)");
        hostButton.setOnAction(e -> {
            try {
                final String myIp;
                final boolean isLocalhost;
                String mIp = "127.0.0.1";
                boolean isLocalhost1 = true;
                try {
                    myIp = InetAddress.getLocalHost().getHostAddress();
                    isLocalhost = myIp.equals("127.0.0.1");
                    System.out.println("Host IP: " + myIp);
                } catch (UnknownHostException ex) {
                    System.out.println("Failed to get IP, using localhost: " + mIp);
                }
                Platform.runLater(() -> ipLabel.setText(isLocalhost1 ? "Failed to get IP, using localhost: " + mIp : "Your IP: " + mIp));
                MultiplayerLogic mpLogic = new MultiplayerLogic(true, myStage, statusLabel);
                App.setMultiplayerLogic(mpLogic);
                mpLogic.startServer();
                Platform.runLater(() -> continueButton.setVisible(true));
                continueButton.setOnAction(ev -> {
                    new Thread(() -> {
                        while (!mpLogic.isConnected()) {
                            try {
                                Thread.sleep(100);
                            } catch (InterruptedException ex) {
                                ex.printStackTrace();
                            }
                        }
                        Platform.runLater(() -> myStage.setScene(dayNightSelectScene));
                    }).start();
                });
            } catch (Exception ex) {
                Platform.runLater(() -> statusLabel.setText("Error: " + ex.getMessage()));
            }
        });

        Button joinButton = new Button("Join game");
        joinButton.setPrefSize(350, 80);
        joinButton.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:35px;-fx-font-weight: bold;-fx-background-color:rgb(255, 0, 208);-fx-border-width:3px;-fx-border-color: rgb(0, 0, 0)");
        joinButton.setOnAction(e -> {
            Pane joinPane = new Pane();
            Label promptLabel = new Label("Enter Host IP:");
            promptLabel.setStyle("-fx-font-size: 28px;");
            promptLabel.setLayoutX(100);
            promptLabel.setLayoutY(100);

            TextField ipInput = new TextField();
            ipInput.setLayoutX(100);
            ipInput.setLayoutY(150);
            ipInput.setPrefWidth(300);

            Button connectButton = new Button("Connect");
            connectButton.setLayoutX(100);
            connectButton.setLayoutY(200);

            Label joinStatusLabel = new Label();
            joinStatusLabel.setLayoutX(100);
            joinStatusLabel.setLayoutY(250);
            joinStatusLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: red;");

            joinPane.getChildren().addAll(promptLabel, ipInput, connectButton, joinStatusLabel);
            Scene joinScene = new Scene(joinPane, 1000, 700);
            myStage.setScene(joinScene);

            connectButton.setOnAction(ev -> {
                String ip = ipInput.getText().trim();
                if (ip.isEmpty()) {
                    joinStatusLabel.setText("Please enter a valid IP address!");
                    return;
                }
                MultiplayerLogic mpLogic = new MultiplayerLogic(false, myStage, joinStatusLabel);
                App.setMultiplayerLogic(mpLogic);
                mpLogic.connectToServer(ip);
                new Thread(() -> {
                    while (!mpLogic.isConnected()) {
                        try {
                            Thread.sleep(100);
                        } catch (InterruptedException ex) {
                            ex.printStackTrace();
                        }
                    }
                    Platform.runLater(() -> myStage.setScene(dayNightSelectScene));
                }).start();
            });
        });

        Back2.setPrefSize(350, 80);
        Back2.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:35px;-fx-font-weight: bold ;-fx-background-color:rgb(184, 36, 36);-fx-border-width:3px;-fx-border-color: rgb(109, 12, 12)");
        VBox vBox = new VBox(30);
        vBox.getChildren().addAll(hostButton, joinButton, Back2);
        vBox.setLayoutX(550);
        vBox.setLayoutY(275);
        mPane.getChildren().addAll(myImageView, vBox, mLabel, ipLabel, statusLabel, continueButton);
        Scene multiPlayerScene = new Scene(mPane, 1000, 700);
        return multiPlayerScene;
    }

    public Scene setUpStartpageScene(Stage myStage, Scene chooseCardScene, Scene dayNightSelectScene) {
        Pane startPane = new Pane();
        ImageView FirstBackground = setUPBackgroundStartPage();

        Button SingleplayerButton = new Button("Single player");
        SingleplayerButton.setPrefSize(300, 80);
        SingleplayerButton.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:25px;-fx-font-weight: bold;-fx-background-color:rgb(218, 76, 76); -fx-border-width:3px;-fx-border-color: rgb(0, 0, 0)");

        Button MultiplayerButton = new Button("Multiplayer");
        MultiplayerButton.setPrefSize(300, 80);
        MultiplayerButton.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:25px;-fx-font-weight: bold;-fx-background-color:rgb(88, 252, 126); -fx-border-width:3px;-fx-border-color: rgb(0, 0, 0)");

        HBox buttons = new HBox(50, SingleplayerButton, MultiplayerButton);
        buttons.setLayoutX(165);
        buttons.setLayoutY(400);

        startPane.getChildren().addAll(FirstBackground, buttons);
        Scene startScene = new Scene(startPane, 1000, 700);

        final Scene singlePlayerSceneFinal = SingleplayerStartScene(myStage, chooseCardScene);
        SingleplayerButton.setOnMouseClicked(e -> {
            myStage.setScene(singlePlayerSceneFinal);
        });
        final Scene multiplayerSceneFinal = MultiplayerStartScene(myStage, chooseCardScene, dayNightSelectScene);
        MultiplayerButton.setOnMouseClicked(e -> {
            myStage.setScene(multiplayerSceneFinal);
        });

        return startScene;
    }

    public Scene setUpchooseCard(Button submit, Button pBack) {
        Pane choseCardpane = new Pane();
        ImageView backImage = new ImageView(new Image("file:images/chooseCardback.jpg"));
        backImage.setOpacity(0.8);
        backImage.setFitHeight(700);
        backImage.setFitWidth(1000);
        Label label = new Label("Please select\n only 6 cards :");
        label.setStyle("-fx-font-family: Constantia Bold ; -fx-font-size:50px;-fx-font-weight: bold");
        label.setLayoutX(100);
        label.setLayoutY(150);
        HBox hBox1 = new HBox(20);
        HBox hBox2 = new HBox(20);
        HBox hBox3 = new HBox(20);
        HBox hBox4 = new HBox(20);

        pBack.setText("Back");
        pBack.setPrefSize(150, 55);
        pBack.setLayoutX(750);
        pBack.setLayoutY(550);
        pBack.setStyle("-fx-font-size:15px; -fx-border-width:1.5px;-fx-border-color:black;-fx-background-color:rgba(207, 6, 6, 1);");

        submit.setText("Submit");
        submit.setPrefSize(150, 55);
        submit.setLayoutX(550);
        submit.setLayoutY(550);
        submit.setStyle("-fx-font-size:15px; -fx-border-width:1.5px;-fx-border-color:black;-fx-background-color:rgb(29, 233, 36);");
        Logic myLogic = App.getLogic();

        myLogic.choosecardLogic(hBox1, hBox2, hBox3, hBox4);

        VBox vBox = new VBox(35);
        vBox.getChildren().addAll(hBox1, hBox2, hBox3, hBox4);
        vBox.setLayoutX(490);
        vBox.setLayoutY(180);

        choseCardpane.getChildren().addAll(backImage, vBox, submit, label, pBack);

        Scene chooseCardscene = new Scene(choseCardpane, 1000, 700);
        return chooseCardscene;
    }

    public void setUpsubmitAction(Button submit, Stage myStage, Scene gamescene, VBox vbox, VBox nightVBox) {
        submit.setOnMouseClicked(e -> {
            MultiplayerLogic mpLogic = App.getMultiplayerLogic();
            Logic myLogic = App.getLogic();
            // چک کردن تعداد کارت‌های انتخاب‌شده
            int selectedCards = 0;
            for (boolean card : App.choosedCard) {
                if (card) selectedCards++;
            }
            if (selectedCards != 6) {
                Platform.runLater(() -> {
                    Label errorLabel = new Label("Please select exactly 6 cards!");
                    errorLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: red;");
                    errorLabel.setLayoutX(550);
                    errorLabel.setLayoutY(500);
                    ((Pane) submit.getScene().getRoot()).getChildren().add(errorLabel);
                    new Timeline(new KeyFrame(Duration.seconds(3), ev -> {
                        ((Pane) submit.getScene().getRoot()).getChildren().remove(errorLabel);
                    })).play();
                });
                return;
            }
            if (mpLogic != null) {
                if (mpLogic.isHost()) {
                    mpLogic.sendReadySignal();
                    new Thread(() -> {
                        int timeout = 30;
                        while (!mpLogic.isPlayer2Ready() && timeout > 0) {
                            try {
                                Thread.sleep(1000);
                                timeout--;
                            } catch (InterruptedException ex) {
                                ex.printStackTrace();
                            }
                        }
                        if (mpLogic.isPlayer2Ready()) {
                            Platform.runLater(() -> {
                                startGame(mpLogic, myLogic, myStage, gamescene, vbox, nightVBox);
                            });
                        } else {
                            Platform.runLater(() -> {
                                updateStatus("Error: Other player did not respond in time!");
                            });
                        }
                    }).start();
                } else {
                    mpLogic.sendReadySignal();
                    new Thread(() -> {
                        try {
                            while (true) {
                                Object message = mpLogic.in.readObject();
                                if (message instanceof String && message.equals("START_ZOMBIES")) {
                                    System.out.println("Client received START_ZOMBIES");
                                    Platform.runLater(() -> {
                                        startGame(mpLogic, myLogic, myStage, gamescene, vbox, nightVBox);
                                    });
                                    break;
                                } else {
                                    System.out.println("Client expected START_ZOMBIES, received: " + message);
                                }
                            }
                        } catch (Exception ex) {
                            System.out.println("Client error waiting for START_ZOMBIES: " + ex.getMessage());
                        }
                    }).start();

                }
            } else {
                startGame(null, myLogic, myStage, gamescene, vbox, nightVBox);

            }
        });
    }

    private void updateStatus(String message) {
        Platform.runLater(() -> {
            Label statusLabel = new Label(message);
            statusLabel.setStyle("-fx-font-size: 20px; -fx-text-fill: red;");
            statusLabel.setLayoutX(100);
            statusLabel.setLayoutY(600);
            Pane root = (Pane) App.getMultiplayerLogic().statusLabel.getScene().getRoot();
            root.getChildren().add(statusLabel);
            new Timeline(new KeyFrame(Duration.seconds(5), ev -> {
                root.getChildren().remove(statusLabel);
            })).play();
        });
    }

    private void startGame(MultiplayerLogic mpLogic, Logic myLogic, Stage myStage, Scene gamescene, VBox vbox, VBox nightVBox) {
        myStage.setScene(gamescene);
        if (nightMode) {
            fog = new Fog(5);
            fog.addAllFog();
            App.topPane.getChildren().add(fog.getFogGridPane());
            myLogic.setUpRandomGrave(3);
        } else {
            myLogic.setUpRandomSun();
        }
        vbox.getChildren().clear();
        nightVBox.getChildren().clear();
        for (int i = 0; i < 8; i++) {
            final int cardIndex = i;
            if (App.choosedCard[i]) {
                vbox.getChildren().add(App.plantCards[i]);
                App.plantCards[i].setOnMouseClicked(event -> {
                    App.plantCards[cardIndex].setOpacity(0.5);
                    App.handleClick("card", null, App.plantCards[cardIndex]);
                });
            } else {
                vbox.getChildren().add(App.LockplantCards[i]);
            }
            if (App.choosedCard[i + 8]) {
                nightVBox.getChildren().add(App.plantCards[i + 8]);
                App.plantCards[i + 8].setOnMouseClicked(event -> {
                    App.plantCards[cardIndex + 8].setOpacity(0.5);
                    App.handleClick("card", null, App.plantCards[cardIndex + 8]);
                });
            } else {
                nightVBox.getChildren().add(App.LockplantCards[i + 8]);
            }
        }
        if (mpLogic != null) {
            if (!mpLogic.isHost()) {
                mpLogic.startZombieReceiver(() -> {}, myStage);
            }
            ZombieSpawner.MultiplayerSpawnZombie(myStage, mpLogic);
        //} else if (mpLogic != null) {
            //mpLogic.startZombieReceiver(() -> {}, myStage);
            //ZombieSpawner.updateZombie(myStage);
        } else ZombieSpawner.SinglePlayerSpawnZombie(myStage);
    }

    public void loseScene(Stage mystage) {
        ImageView loseback = new ImageView(new Image("file:images/losebackground.png"));
        loseback.setFitHeight(700);
        loseback.setFitWidth(1000);
        Pane mPane = new Pane();
        mPane.getChildren().addAll(loseback);
        Scene loseScene = new Scene(mPane, 1000, 700);
        mystage.close();
        Stage endStage = new Stage();
        endStage.setScene(loseScene);
        endStage.show();
    }

    public void winScene(Stage myStage) {
        ImageView winBackground = new ImageView(new Image("file:images/winbackground.png"));
        winBackground.setFitHeight(700);
        winBackground.setFitWidth(1000);
        Pane winPane = new Pane();
        winPane.getChildren().add(winBackground);
        Scene winScene = new Scene(winPane, 1000, 700);
        myStage.close();
        Stage winStage = new Stage();
        winStage.setScene(winScene);
        winStage.show();
    }

    public Scene setUpchooseDayORNight(Stage myStage, Scene chooseCard, ImageView background) {
        Pane bPane = new Pane();
        ImageView back = new ImageView(new Image("file:images/3dback.jpg"));
        back.setFitHeight(700);
        back.setFitWidth(1000);
        Button Day = new Button("Day");
        Button Night = new Button("Night");
        Label Choosemode = new Label("Please Choose which mode\n do you want to play with : ");
        Choosemode.setStyle("-fx-font-family: Constantia Bold ; -fx-font-size:50px;-fx-font-weight: bold");
        Choosemode.setLayoutX(180);
        Choosemode.setLayoutY(200);
        Day.setPrefSize(350, 90);
        Night.setPrefSize(350, 90);

        Day.setLayoutX(140);
        Night.setLayoutX(510);

        Day.setLayoutY(450);
        Night.setLayoutY(450);

        Day.setOnMouseClicked(e -> {
            myStage.setScene(chooseCard);
            background.setImage(new Image("file:images/background1.png"));
        });
        Night.setOnMouseClicked(e -> {
            background.setImage(new Image("file:images/background2.png"));
            myStage.setScene(chooseCard);
            nightMode = true;
        });
        Night.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:25px;-fx-font-weight: bold;-fx-background-color:rgba(107, 88, 252, 1); -fx-border-width:3px;-fx-border-color: rgb(0, 0, 0)");
        Day.setStyle("-fx-font-family: Cambria Italic ; -fx-font-size:25px;-fx-font-weight: bold;-fx-background-color:rgba(205, 193, 20, 1); -fx-border-width:3px;-fx-border-color: rgb(0, 0, 0)");
        bPane.getChildren().addAll(back, Day, Night, Choosemode);
        Scene DayOrNight = new Scene(bPane, 1000, 700);
        return DayOrNight;
    }
}