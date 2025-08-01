import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class SetImages {
    public ImageView[] CardplantsImage(){
        ImageView[] imageview = new ImageView[16];

        imageview[0] = new ImageView(new Image("file:images/sunflowerCard.png")); //sunFlower
        imageview[1] = new ImageView(new Image("file:images/peashooterCard.png")); //peashooter
        imageview[2] = new ImageView(new Image("file:images/repeaterCard.png")); //repeaterCard
        imageview[3] = new ImageView(new Image("file:images/SnowPeaCard.png")); //SnowPea
        imageview[4] = new ImageView(new Image("file:images/wallnutCard.png")); // wallnutCard
        imageview[5] = new ImageView(new Image("file:images/Tall-nutCard.png")); //Tall-nut
        imageview[6] = new ImageView(new Image("file:images/cherrybombCard.png")); //cherrybombCard
        imageview[7] = new ImageView(new Image("file:images/jalapenoCard.png")); //jalapenoCard
        // night cards
        imageview[8] = new ImageView(new Image("file:images/IceShroomCard.jpg")); //iceShroomCard
        // imageview[9] = new ImageView(new Image("file:images/CoffeeBeanCard.png"));//CoffeeBeanCard
        imageview[9]= new ImageView(new Image("file:images/DoomShroomCard.png"));//DoomShroomCard
        imageview[10]= new ImageView(new Image("file:images/GraveBusterCard.png"));//GraveBusterCard
        imageview[11]= new ImageView(new Image("file:images/HypnoShroomCard.png"));//HypnoShroomCard
        imageview[12]= new ImageView(new Image("file:images/PlanternCard.png"));//PlanternCard
        imageview[13]= new ImageView(new Image("file:images/PuffShroomCard.png"));//PuffShroomCard
        imageview[14]= new ImageView(new Image("file:images/ScaredyShroomCard.png"));//ScaredyShroomCard
        imageview[15]= new ImageView(new Image("file:images/BloverCard.png"));//BloverCard

        for (ImageView image: imageview){
            image.setFitHeight(50);
            image.setFitWidth(80);
            
        }

        return imageview;
    }

    public ImageView[] LockCardplantsImage(){
        ImageView[] imageview = new ImageView[16];

        imageview[0] = new ImageView(new Image("file:images/LocksunflowerCard.png")); //sunFlower
        imageview[1] = new ImageView(new Image("file:images/LockpeashooterCard.png")); //peashooter
        imageview[2] = new ImageView(new Image("file:images/LockrepeaterCard.png")); //repeaterCard
        imageview[3] = new ImageView(new Image("file:images/LockSnowPeaCard.png")); //SnowPea
        imageview[4] = new ImageView(new Image("file:images/LockwallnutCard.png")); // wallnutCard
        imageview[5] = new ImageView(new Image("file:images/LockTall-nutCard.png")); //Tall-nut
        imageview[6] = new ImageView(new Image("file:images/LockcherrybombCard.png")); //cherrybombCard
        imageview[7] = new ImageView(new Image("file:images/LockjalapenoCard.png")); //jalapenoCard
        // night cards
        imageview[8] = new ImageView(new Image("file:images/LockIceShroomCard.png")); //iceShroomCard
        // imageview[9] = new ImageView(new Image("file:images/LockCoffeeBeanCard.png"));//CoffeeBeanCard
        imageview[9]= new ImageView(new Image("file:images/LockDoomShroomCard.png"));//DoomShroomCard
        imageview[10] = new ImageView(new Image("file:images/LockGraveBusterCard.png"));//GraveBusterCard
        imageview[11] = new ImageView(new Image("file:images/LockHypnoShroomCard.png"));//HypnoShroomCard
        imageview[12] = new ImageView(new Image("file:images/LockPlanternCard.png"));//PlanternCard
        imageview[13] = new ImageView(new Image("file:images/LockPuffShroomCard.png"));//PuffShroomCard
        imageview[14] = new ImageView(new Image("file:images/LockScaredyShroomCard.png"));//ScaredyShroomCard
        imageview[15] = new ImageView(new Image("file:images/LockBloverCard.png"));//BloverCard
        for (ImageView image: imageview){
            image.setFitHeight(50);
            image.setFitWidth(80);
            
        }

        return imageview;
    }
    
}
