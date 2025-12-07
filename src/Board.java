import java.util.concurrent.ThreadLocalRandom;
public class Board {
    Cell[][] cells;
    Board(int boardsize,int numberOfSnakes,int numberOfLadders){
        //two functions basically
        //1. initialize cells
        intitalizecells(boardsize);
        //2. place snakes and ladders
        addSnakesLadders(cells,numberOfSnakes,numberOfLadders);

    }


    private void intitalizecells(int boardsize) {
        cells=new Cell[boardsize][boardsize];
       for(int i=0;i<boardsize;i++){
           for(int j=0;j<boardsize;j++){
               Cell cellobj=new Cell();
               cells[i][j]=cellobj;
           }
       }
    }
    private void addSnakesLadders(Cell[][] cells, int numberOfSnakes, int numberOfLadders) {
        while(numberOfSnakes>0){
            int snakehead=ThreadLocalRandom.current().nextInt(1, cells.length*cells.length - 1);
            int snaketail=ThreadLocalRandom.current().nextInt(1, cells.length*cells.length - 1);
            if(snaketail>=snakehead){
                continue;
            }
            Jump snakeobj=new Jump();
            snakeobj.startpos=snakehead;
            snakeobj.endpos=snaketail;
            Cell cell=getCell(snakehead);
            if(cell.jump==null){
                cell.jump=snakeobj;
                numberOfSnakes--;
            }
        }
        while(numberOfLadders>0){
            int ladderstart=ThreadLocalRandom.current().nextInt(1, cells.length*cells.length - 1);
            int ladderend=ThreadLocalRandom.current().nextInt(1, cells.length*cells.length - 1);
            if(ladderstart>=ladderend){
                continue;
            }
            Jump snakeobj=new Jump();
            snakeobj.startpos=ladderstart;
            snakeobj.endpos=ladderend;
            Cell cell=getCell(ladderstart);
            if(cell.jump==null){
                cell.jump=snakeobj;
                numberOfLadders--;
            }
        }
    }

    Cell getCell(int playerpos) {
        int boardrow=playerpos/cells.length;
        int boardcol=playerpos%cells.length;
        return cells[boardrow][boardcol];
    }
}
