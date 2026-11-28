package part05;
import java.util.Arrays;
public class BridgeCards {
    public static void main(String[] args){
        int[] deck = new int[52];
        String[] suits = {"黑桃","红桃","方块","梅花"};
        String[] ranks = {"A","K","Q","J","10","9",
                        "8","7","6","5","4","3","2"};
        
        for (int i = 0;i < deck.length;i++) deck[i] = i;
        
        for (int i = 0;i < deck.length;i++){
            int index = (int)(Math.random() * deck.length);
            int t = deck[i];
            deck[i] = deck[index];
            deck[index] = t;
        }

        Arrays.sort(deck,0,13);
        Arrays.sort(deck,13,26);
        Arrays.sort(deck,26,39);
        Arrays.sort(deck,39,52);

        for (int i = 0;i < 52;i++){
            if (i % 13 == 0) System.out.print("玩家" + (i /13 + 1) + ":");
            String suit = suits[deck[i] / 13];
            String rank = ranks[deck[i] % 13];
            System.out.printf("%s%s ",suit,rank);
            if ((i + 1) % 13 == 0) System.out.println();
        }
    }
}
