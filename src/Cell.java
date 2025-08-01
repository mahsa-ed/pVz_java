

public class Cell {
    private int row;
    private int col;
    private Plants plantedPlant; // می تواند از نوع عمومی Plant باشد
    private Zombie zombie;
    private boolean isBlocked = false;
    private boolean isGrave = false;
    private Grave grave;
    
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.plantedPlant = null; // در ابتدا خانه خالی است
    }
    public boolean hasZombie(){
        return (zombie!=null && zombie.isAlive());
    }

    public void removeZombie(){
        //zombie.die();
        zombie=null;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isEmptyPlant() {
        return plantedPlant == null;
    }

    public boolean isEmptyZombie() {
        return zombie == null;
    }

    public void setPlant(Plants plant) {
        this.plantedPlant = plant;
    }

    public void setZombie(Zombie zombie) {this.zombie = zombie;}

    public Zombie getZombie() {return zombie;}

    public Plants getPlant() {
        return plantedPlant;
    }

    public void removePlant() {
        this.plantedPlant = null;
    }

    public void setBlocked() {
        isBlocked = true;
    }
    public boolean isDlocked() {return this.isBlocked;}

    public Grave getGrave(){return this.grave;}
    public void setGrave(Grave grave){this.grave = grave;}

    public boolean getIsGrave() {return this.isGrave;}
    public void setIsGrave(boolean isGrave){this.isGrave=isGrave;}
}