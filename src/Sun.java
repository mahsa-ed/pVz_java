import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;
import java.util.Random;
import java.util.random.*;
public class Sun {
    private ImageView sunImage = new ImageView(new Image("file:images/Sun.gif"));
    private final int sunscore = 25;
    private Timeline generateSun;
    private Timeline fallTimeline;
    private int Row;
    private int Col;
    private double startY = 0;
    private double endY ; // Adjust this value based on your scene height

    public Sun(int Row, int Col) {
        this.Row = Row;
        this.Col = Col;
        sunImage.setPreserveRatio(false);
        sunImage.setFitHeight(50);
        sunImage.setFitWidth(50);
        endY = Row*70 + 310;
        sunImage.setLayoutX(Col * 70 + 235); // Adjust cell size and offset as needed
        sunImage.setLayoutY(startY);

        // Animate falling sun
        fallTimeline = new Timeline(
            new KeyFrame(Duration.millis(10), e -> {
                double y = sunImage.getLayoutY();
                if (y < endY) {
                    sunImage.setLayoutY(y + 2); // Adjust speed as needed
                } else {
                    fallTimeline.stop();
                }
            })
        );
        fallTimeline.setCycleCount(Timeline.INDEFINITE);
        fallTimeline.play();

        generateSun = new Timeline(new KeyFrame(Duration.seconds(10), e -> {
            die();
        }));
        generateSun.play();

        sunImage.setOnMouseClicked(event -> {
            App.addSun(sunscore);
            die();
        });
        App.pane.getChildren().add(sunImage);
    }

    public Sun() {
        this(new Random().nextInt(5), new Random().nextInt(9));
    }

    public void die() {
        generateSun.stop();
        if (fallTimeline != null) fallTimeline.stop();
        if (sunImage != null && sunImage.isVisible()) {
            sunImage.setVisible(false);
            App.pane.getChildren().remove(sunImage); ///+++++
            sunImage = null;
        }
    }


    public ImageView getSunImage() {
        return sunImage;
    }
}
