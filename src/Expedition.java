import java.util.Random;

public class Expedition {
    private char[][] map;
    private int row;
    private int column;
    private int energy;
    private int maxEnergy;
    private int collectedRelics;
    private int requiredRelics;
    private int moves;
    private String status;

    public Expedition() {
        this.map = new char[0][0];
        this.row = -1;
        this.column = -1;
        this.energy = 0;
        this.maxEnergy = 0;
        this.collectedRelics = 0;
        this.requiredRelics = 0;
        this.moves = 0;
        this.status = "NOT_STARTED";
    }

    public char[][] getMap() {
        return map;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getCollectedRelics() {
        return collectedRelics;
    }

    public int getRequiredRelics() {
        return requiredRelics;
    }

    public int getMoves() {
        return moves;
    }

    public String getStatus() {
        return status;
    }

    // to set positions for each game char
    private void createCoordinate(char[][] map, Random rnd, char obj){
        int rowLength = map.length;
        int colLength = map[0].length;
        int rowPos, colPos;
        while(true){
            rowPos = rnd.nextInt(0,rowLength);
            colPos = rnd.nextInt(0, colLength);
            if(map[rowPos][colPos] == '.'){
                map[rowPos][colPos] = obj;
                break;
            }
        }
    }

    public boolean startNewGame(int rows, int cols){
        Random rnd = new Random(System.currentTimeMillis());
        if((rows < 5 || rows > 12)||(cols < 5 || cols > 12)){
            System.out.println("Invalid cols and rows. RETURNED FALSE");
            return false;
        }
        // Creatin map
        char[][] tempMap = new char[rows][cols];
        for(int i = 0;i < rows;i++){
            for(int j = 0;j < cols; j++){
                tempMap[i][j] = '.';
            }
        }
        tempMap[0][0] = 'S'; // Starting point set to 0,0 index
        //for exit (X)
        createCoordinate(tempMap,rnd,'X');
        //for relics
        for(int i = 0;i<3;i++) createCoordinate(tempMap,rnd,'R');
        //dor hazards
        for(int i = 0;i<3;i++) createCoordinate(tempMap,rnd,'H');
        //for Supply cache
        createCoordinate(tempMap,rnd,'C');

        return true;

    }

    public String move(String direction){

    }

}
