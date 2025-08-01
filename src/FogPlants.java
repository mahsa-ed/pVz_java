import javafx.scene.image.Image;

public abstract class FogPlants extends Plants {
    protected Fog fog = Graphic.fog;
    public FogPlants(int price, int rechargeTime, Image displayImageView) {
        super(price, 4, rechargeTime, displayImageView);
    }
    public abstract void deleteFog();
}
