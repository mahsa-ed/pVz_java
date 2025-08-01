import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class MultiplayerLogic {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private ObjectOutputStream out;
    public ObjectInputStream in;
    private boolean isHost;
    private Stage stage;
    public Label statusLabel;
    private boolean isPlayer2Ready = false;
    private boolean isHostReady = false;
    private boolean isConnected = false;
    private boolean hasSentReady = false;

    public MultiplayerLogic(boolean isHost, Stage stage, Label statusLabel) {
        this.isHost = isHost;
        this.stage = stage;
        this.statusLabel = statusLabel;
    }

    public void startServer() {
        new Thread(() -> {
            try {
                serverSocket = new ServerSocket(5050);
                Thread.sleep(1000);
                updateStatus("Waiting for player 2 to connect...");
                clientSocket = serverSocket.accept();
                out = new ObjectOutputStream(clientSocket.getOutputStream());
                out.flush();
                in = new ObjectInputStream(clientSocket.getInputStream());
                isConnected = true;
                updateStatus("Player 2 joined!");
                waitForPlayer2Ready();
                if (isHost) {
                    startHostReceiver(); // شروع دریافت پیام‌ها در سرور
                }
            } catch (IOException e) {
                updateStatus("Error starting server: " + e.getMessage());
            } catch (InterruptedException e) {
                updateStatus("Server interrupted: " + e.getMessage());
            }
        }).start();
    }

    public void connectToServer(String ip) {
        new Thread(() -> {
            try {
                clientSocket = new Socket(ip, 5050);
                out = new ObjectOutputStream(clientSocket.getOutputStream());
                out.flush();
                in = new ObjectInputStream(clientSocket.getInputStream());
                isConnected = true;
                updateStatus("Connected to host!");
                waitForHostAck();
            } catch (IOException e) {
                updateStatus("Connection failed: " + e.getMessage());
            }
        }).start();
    }

    private void updateStatus(String message) {
        Platform.runLater(() -> {
            if (statusLabel != null) {
                statusLabel.setText(message);
            }
        });
    }

    public void sendReadySignal() {
        if (!isConnected || out == null) {
            updateStatus("Cannot send ready signal: Not connected!");
            return;
        }
        if (hasSentReady) {
            System.out.println("Already sent READY signal, skipping...");
            return;
        }
        try {
            out.writeObject("READY");
            out.flush();
            hasSentReady = true;
            System.out.println("Sent READY signal from " + (isHost ? "host" : "client"));
            if (isHost) {
                isHostReady = true;
                checkBothReady();
            }
        } catch (IOException e) {
            updateStatus("Error sending ready signal: " + e.getMessage());
            System.out.println("Error sending READY: " + e.getMessage());
        }
    }

    private void waitForPlayer2Ready() {
        new Thread(() -> {
            try {
                Object message = in.readObject();
                if (message instanceof String && message.equals("READY")) {
                    isPlayer2Ready = true;
                    updateStatus("Player 2 ready!");
                    System.out.println("Received READY from client");
                    out.writeObject("PLAYER2_ACK");
                    out.flush();
                    checkBothReady();
                } else {
                    updateStatus("Unexpected message received: " + message);
                    System.out.println("Unexpected message in waitForPlayer2Ready: " + message);
                }
            } catch (Exception e) {
                updateStatus("Error receiving ready signal: " + e.getMessage());
                System.out.println("Error in waitForPlayer2Ready: " + e.getMessage());
            }
        }).start();
    }

    private void waitForHostAck() {
        new Thread(() -> {
            try {
                Object message = in.readObject();
                if (message instanceof String && message.equals("PLAYER2_ACK")) {
                    System.out.println("Received PLAYER2_ACK from host");
                    sendReadySignal();
                } else {
                    updateStatus("Expected PLAYER2_ACK, received: " + message);
                    System.out.println("Expected PLAYER2_ACK, received: " + message);
                }
            } catch (Exception e) {
                updateStatus("Error receiving host ack: " + e.getMessage());
                System.out.println("Error in waitForHostAck: " + e.getMessage());
            }
        }).start();
    }

    private void checkBothReady() {
        if (isHost && isHostReady && isPlayer2Ready) {
            try {
                out.writeObject("START_ZOMBIES");
                out.flush();
                System.out.println("Sent START_ZOMBIES from host");
                Platform.runLater(() -> {
                    updateStatus("Both players ready! Starting game...");
                });
            } catch (IOException e) {
                updateStatus("Error starting game: " + e.getMessage());
                System.out.println("Error sending START_ZOMBIES: " + e.getMessage());
            }
        }
    }

    public void sendZombieInfo(ZombieInfo zombieInfo) {
        if (isHost && isConnected && out != null) {
            try {
                out.writeObject(zombieInfo);
                out.flush();
            } catch (IOException e) {
                updateStatus("Error sending zombie info: " + e.getMessage());
                System.out.println("Error sending zombie info: " + e.getMessage());
            }
        }
    }

    public void sendGameResult(boolean isWin) {
        if (isConnected && out != null) {
            try {
                out.writeObject(new GameResult(isWin));
                out.flush();
                System.out.println("Sent game result: " + (isWin ? "Win" : "Lose"));
            } catch (IOException e) {
                updateStatus("Error sending game result: " + e.getMessage());
                System.out.println("Error sending game result: " + e.getMessage());
            }
        }
    }

    private void startHostReceiver() {
        if (isHost && isConnected) {

            new Thread(() -> {
                try {
                    while (true) {
                        System.out.println("ghabl az object");
                        Object obj = in.readObject();
                        System.out.println("object: " + obj);
                        System.out.println("payam az client resid");
                        if (obj instanceof GameResult) {
                            System.out.println("payam gameResult bood");
                            Platform.runLater(() -> {
                                Graphic myGraphic = new Graphic();
                                GameResult result = (GameResult) obj;
                                // نمایش نتیجه معکوس برای سرور
                                if (result.isWin) {
                                    myGraphic.loseScene(stage); // اگر کلاینت برد، سرور می‌بازد
                                } else {
                                    myGraphic.winScene(stage); // اگر کلاینت باخت، سرور می‌برد
                                }
                                Zombie.gamefinished = true;
                                ZombieSpawner.zombieSpawnTimeLine.stop();
                                closeConnections();
                            });
                        } else {
                            System.out.println("Unexpected object received in startHostReceiver: " + obj);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Error receiving game result: " + e.getMessage());
                }
            }).start();
        }
    }

    public void startZombieReceiver(Runnable onZombieReceived, Stage myStage) {
        if (!isHost && isConnected) {
            new Thread(() -> {
                try {
                    while (true) {
                        Object obj = in.readObject();
                        if (obj instanceof ZombieInfo) {
                            Platform.runLater(() -> {
                                try {
                                    ZombieInfo zombieInfo = (ZombieInfo) obj;
                                    Zombie newZombie = createZombieFromInfo(zombieInfo);
                                    App.activeZombies.add(newZombie);
                                    if (App.gameGrid != null) {
                                        App.gameGrid.addZombie(newZombie.getLane(), newZombie.getCol(), newZombie);
                                    }
                                    onZombieReceived.run();
                                } catch (Exception e) {
                                    System.out.println("Error processing zombie: " + e.getMessage());
                                }
                            });
                        } else if (obj instanceof GameResult) {
                            Platform.runLater(() -> {
                                Graphic myGraphic = new Graphic();
                                GameResult result = (GameResult) obj;
                                // نمایش نتیجه معکوس برای کلاینت
                                if (result.isWin) {
                                    myGraphic.loseScene(myStage); // اگر میزبان برد، کلاینت می‌بازد
                                } else {
                                    myGraphic.winScene(myStage); // اگر میزبان باخت، کلاینت می‌برد
                                }
                                Zombie.gamefinished = true;
                                ZombieSpawner.zombieSpawnTimeLine.stop();
                                closeConnections();
                            });
                        } else {
                            System.out.println("Unexpected object received in startZombieReceiver: " + obj);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("Error receiving zombie or game result: " + e.getMessage());
                }
            }).start();
        }
    }

    private Zombie createZombieFromInfo(ZombieInfo info) {
        switch (info.type) {
            case 0: return new BasicZombie(info.row);
            case 1: return new ConeheadZombie(info.row);
            case 2: return new ScreenDoorZombie(info.row);
            case 3: return new ImpZombie(info.row);
            default: return new BasicZombie(info.row);
        }
    }

    public boolean isPlayer2Ready() {
        return isPlayer2Ready;
    }

    public boolean isConnected() {
        return isConnected;
    }

    public void closeConnections() {
        try {
            if (out != null) out.close();
            if (in != null) in.close();
            if (clientSocket != null) clientSocket.close();
            if (serverSocket != null) serverSocket.close();
        } catch (IOException e) {
            updateStatus("Error closing connections: " + e.getMessage());
            System.out.println("Error closing connections: " + e.getMessage());
        }
    }

    public boolean isHost() {
        return isHost;
    }
}
