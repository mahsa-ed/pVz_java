import java.util.ArrayList;
import java.util.List;

public class GameState {
    private int sunScore;
    private List<PlantState> plants;
    private List<ZombieState> zombies;
    private boolean[] choosedCard;
    private double counter;
    private List<CardState> plantCardsState;

    // Constructor
    public GameState(int sunScore, List<PlantState> plants, List<ZombieState> zombies,
                     boolean[] choosedCard, double counter, List<CardState> plantCardsState) {
        this.sunScore = sunScore;
        this.plants = plants;
        this.zombies = zombies;
        this.choosedCard = choosedCard;
        this.counter = counter;
        this.plantCardsState = plantCardsState;
    }

    // Getters and Setters
    public int getSunScore() { return sunScore; }
    public void setSunScore(int sunScore) { this.sunScore = sunScore; }
    public List<PlantState> getPlants() { return plants; }
    public void setPlants(List<PlantState> plants) { this.plants = plants; }
    public List<ZombieState> getZombies() { return zombies; }
    public void setZombies(List<ZombieState> zombies) { this.zombies = zombies; }
    public boolean[] getChoosedCard() { return choosedCard; }
    public void setChoosedCard(boolean[] choosedCard) { this.choosedCard = choosedCard; }
    public double getCounter() { return counter; }
    public void setCounter(double counter) { this.counter = counter; }
    public List<CardState> getPlantCardsState() { return plantCardsState; }
    public void setPlantCardsState(List<CardState> plantCardsState) { this.plantCardsState = plantCardsState; }
}

// Class to store plant state
class PlantState {
    private String type; // e.g., "Sunflower", "PeaShooter"
    private int row;
    private int col;
    private int hp;

    public PlantState(String type, int row, int col, int hp) {
        this.type = type;
        this.row = row;
        this.col = col;
        this.hp = hp;
    }

    // Getters and Setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getRow() { return row; }
    public void setRow(int row) { this.row = row; }
    public int getCol() { return col; }
    public void setCol(int col) { this.col = col; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
}

// Class to store zombie state
class ZombieState {
    private String type; // e.g., "BasicZombie", "ConeheadZombie"
    private int lane;
    private double layoutX;
    private int hp;

    public ZombieState(String type, int lane, double layoutX, int hp) {
        this.type = type;
        this.lane = lane;
        this.layoutX = layoutX;
        this.hp = hp;
    }

    // Getters and Setters
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public int getLane() { return lane; }
    public void setLane(int lane) { this.lane = lane; }
    public double getLayoutX() { return layoutX; }
    public void setLayoutX(double layoutX) { this.layoutX = layoutX; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
}

// Class to store plant card state
class CardState {
    private int index;
    private boolean isDisabled;
    private double clipWidth; // For recharge progress
    private double remainingTime; // Time remaining for recharge (seconds)

    public CardState(int index, boolean isDisabled, double clipWidth, double remainingTime) {
        this.index = index;
        this.isDisabled = isDisabled;
        this.clipWidth = clipWidth;
        this.remainingTime = remainingTime;
    }

    // Getters and Setters
    public int getIndex() { return index; }
    public void setIndex(int index) { this.index = index; }
    public boolean isDisabled() { return isDisabled; }
    public void setDisabled(boolean disabled) { isDisabled = disabled; }
    public double getClipWidth() { return clipWidth; }
    public void setClipWidth(double clipWidth) { this.clipWidth = clipWidth; }
    public double getRemainingTime() { return remainingTime; } // Getter for remainingTime
    public void setRemainingTime(double remainingTime) { this.remainingTime = remainingTime; } // Optional setter
}
