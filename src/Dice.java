import java.util.concurrent.ThreadLocalRandom;
public class Dice {
    int dicecount;
    //ranges for dice
    int min=1;
    int max=6;
    public Dice(int dicecount){
        this.dicecount=dicecount;
    }
    public int rolldice(){
        int total=0;
        int diceused=0;
        while(diceused<dicecount){
            total+=ThreadLocalRandom.current().nextInt(min, max + 1);
            diceused++;
        }
        return total;
    }
}
