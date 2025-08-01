import java.io.Serializable;

public class GameResult implements Serializable {
    private static final long serialVersionUID = 1L;
    public boolean isWin; // true for win, false for lose

    public GameResult(boolean isWin) {
        this.isWin = isWin;
    }
}