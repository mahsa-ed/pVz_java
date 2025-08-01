import javafx.application.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;



public class Bullet {
    private ImageView view;
    private double x;

    public Bullet(Image image, double startX, double startY) {
        view = new ImageView(image);
        view.setLayoutX(startX);
        view.setLayoutY(startY);
        this.x = startX;
    }

    public void move(){
        x += 3; // sorat bullet = 5
        view.setLayoutX(x);
    }

    public boolean isOutOfBounds(double paneWidth) {
        return x > paneWidth;
    }

    public ImageView getView() {
        return view;
    }
}

