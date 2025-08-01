import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;

public class Planting {

    

    public Plants planting(int i, int sunScore){
        Plants plant=null;

        if (i==0){
            plant=new Sunflower();
        } //{price = 50} //sunFlower
        else if (i==1){         
            plant = new PeaShooter();
        } // peaShooter
        else if (i==2){
            plant=new Repeater();
        } //repeater
        else if (i==3){
            plant=new SnowPea();
        } //SnowPea
        else if (i==4){
            plant=new WallNut();
        } //wallnutCard
        else if (i==5){
            plant=new TallNut();
        } //Tall-nut
        else if (i==6){
            plant = new CherryBomb();
        } //cherrybombCard
        else if (i==7){
            plant = new Jalapeno();
        } //jalapenoCard
        else if (i==8){
            plant = new IceShroom();
        }
        else if (i==9){
            plant = new DoomShroom();
        }
        else if (i==10){
            plant = new GraveBuster();
        }
        else if (i==11){
            plant = new HypnoShroom();
        }
        else if (i==12){
            plant = new Plantern();
        }
        else if (i==13){
            plant = new PuffShroom();
        }
        else if (i==14){
            plant = new ScaredyShroom();
        }
        else if (i==15){
            plant = new Blover();
        }
        else {
            return null;
        }

        
        if (plant == null || !checkScore(plant.getPrice(), sunScore)) {
            if (plant != null) { // اگر plant null نیست ولی امتیاز کافی نیست
                //.println("خورشید کافی برای کاشت " + plant.getClass().getSimpleName() + " ندارید. قیمت: " + plant.getPrice() + "، خورشید فعلی: " + sunScore);
            }
            return null;
        }
        return plant;
    
    }

    private boolean checkScore(int price, int sunScore){
        return sunScore>=price;
    }
    public static boolean checkMap(GridPane grid, int i,int j){
        //////check the selected position for planting
        return  true;
    }
}
