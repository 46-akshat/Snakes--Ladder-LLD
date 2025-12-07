import java.util.*;
public class Game {
    Board board;
    Dice dice;
    Deque<Player> players;
    Player winner;

    public Game() {
        players=new LinkedList<>();
        initializeGame();
    }

    private void initializeGame() {
        board = new Board(10, 5, 4);
        dice = new Dice(1);
        winner = null;
        addPlayers();
    }

    private void addPlayers() {
        Player player1 = new Player("Player-1", 0);
        Player player2 = new Player("Player-2", 0);
        players.add(player1);
        players.add(player2);

    }

    public void startGame() {
        while (winner == null) {
            //check whose turn is now
            Player playerTurn = findPlayerTurn();
            System.out.println("Player turn:" + playerTurn.id + " current position is: " + playerTurn.currentpos);
            //roll the dice
            int diceValue = dice.rolldice();
            System.out.println("Dice value rolled: " + diceValue);
            //get the new position
            int playernewpos = playerTurn.currentpos + diceValue;
            playernewpos = jumpCheck(playernewpos);
            playerTurn.currentpos = playernewpos;
            System.out.println("Player turn:" + playerTurn.id + " new Position is: " + playernewpos);
            //check for winner
            if (playernewpos >= board.cells.length * board.cells.length - 1) {
                winner = playerTurn;

            }

        }
        System.out.println("Winner is: " + winner.id);
    }
    private Player findPlayerTurn(){
      Player playerturns= players.removeFirst();
        players.addLast(playerturns);
        return playerturns;
    }
    private int jumpCheck(int playernewpos){
        if(playernewpos>board.cells.length*board.cells.length-1){
            return playernewpos;
        }
        Cell cell=board.getCell(playernewpos);
        if(cell.jump!=null && cell.jump.startpos==playernewpos){
            String jumpBy=cell.jump.startpos<cell.jump.endpos?"Ladder":"Snake";
            System.out.println("[+] Jump done by: " + jumpBy);
            return cell.jump.endpos;
        }
        return playernewpos;
    }
}
