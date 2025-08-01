import java.io.Serializable;

public class ZombieInfo implements Serializable {
    private static final long serialVersionUID = 1L; // برای هماهنگی نسخه‌ها
    public int type;
    public int row;

    public ZombieInfo(int type, int row) {
        this.type = type;
        this.row = row;
    }
}