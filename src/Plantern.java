import javafx.scene.image.Image;

public class Plantern extends FogPlants {
    public Plantern() {
        super(25, 10,new Image("file:images/Plantern.gif"));
        Logic.activePlanterns.add(this);
    }

    public void deleteFog(){
        if (fog != null) {
            int startY = Math.max(0, row - 1);
            int startX = Math.max(0, col - 1);
            int endY = Math.min(4, row + 1);
            int endX = Math.min(9, col + 1);
            for (int i = startY; i <= endY; i++) {
                for (int j = startX; j <= endX; j++) {
                    fog.removeFog(i,j);
                }
            }
        }
    }

    @Override
    public void die(){
        super.die();
        Logic.activePlanterns.remove(this);
        if(fog!=null && Logic.activeBlovers.isEmpty()){
            Graphic.fog.addAllFog();
            for(Plantern p:Logic.activePlanterns){
                p.deleteFog();
            }
        }
    }
}
