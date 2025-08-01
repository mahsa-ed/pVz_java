public class GameGrid {
    private Cell[][] gridCells;
    private int rows;
    private int cols;

    public GameGrid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        gridCells = new Cell[rows][cols];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                gridCells[r][c] = new Cell(r, c); // هر خانه را با یک شیء Cell مقداردهی کنید
            }
        }
    }
    public boolean containsZombie(int row, int col) {
    Cell targetCell = getCell(row, col);
    return targetCell != null && targetCell.hasZombie();
    }

    public void removeZombie(int row, int col) {
        Cell targetCell = getCell(row, col);
        if (targetCell != null) {
        targetCell.removeZombie();
        }
    } 
    //-------------------------------------------------------------------------------
    // ... در کلاس GameGrid ...
    public void addZombie(int row, int col, Zombie zombie) {
    // از gridCells به جای grid استفاده کنید
        if (row >= 0 && row < rows && col >= 0 && col < cols) { // از rows و cols کلاس GameGrid استفاده کنید
            gridCells[row][col].setZombie(zombie); // <-- اینجا را اصلاح کنید
        // همچنین می‌توانید لیست زامبی‌های فعال را در GameGrid نگه دارید
        // این به شما کمک می‌کند تا حرکت و تعامل زامبی‌ها را مدیریت کنید
        // مثلا: activeZombies.add(zombie); // اگر چنین لیستی دارید
    } else {
        System.err.println("Attempted to add zombie out of bounds: row=" + row + ", col=" + col);
    }
}
// ...
// ...
    public Cell getCell(int row, int col) {
        if (row >= 0 && row < rows && col >= 0 && col < cols) {
            return gridCells[row][col];
        }
        return null; // یا یک استثنا پرتاب کنید
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public boolean addPlant(int row, int col, Plants plant) {
        Cell targetCell = getCell(row, col);
        if (targetCell != null && targetCell.isEmptyPlant() && !targetCell.isDlocked()) {
            if(plant instanceof GraveBuster){
                if(targetCell.getIsGrave()){
                    targetCell.setPlant(plant);
                    plant =(GraveBuster) plant;
                    ((GraveBuster) plant).setGrave(targetCell.getGrave());
                    return true;
                }
            } else if(!targetCell.getIsGrave()){
                targetCell.setPlant(plant);
                return true;
            }
        }
        return false; // کاشت موفقیت آمیز نبود (یا خانه پر بود یا مختصات نامعتبر بود)
    }
    public boolean zombiezombie (int row ,int col, Zombie zombie){
         Cell targetCell = getCell(row, col);
        if (targetCell != null && targetCell.isEmptyZombie()) {
            targetCell.setZombie(zombie);
            return true;
        }
        return false; // کاشت موفقیت آمیز نبود (یا خانه پر بود یا مختصات نامعتبر بود)
    }
    public void removePlant(int row, int col) {
        Cell targetCell = getCell(row, col);
        if (targetCell != null) {
            targetCell.removePlant();
        }
    }

    public boolean hasZombieInRow(int plantRow,int plantCol) {
        if (plantRow >= 0 && plantRow < rows) {
            for (int c = plantCol; c < cols; c++) {
                if (gridCells[plantRow][c].hasZombie()) {
                    return true;
                }
            }
        }
        return false;
    }
}