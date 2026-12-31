import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CardDemo {
    public static final String[] suits = {"♥","♠","♣","♦"};

    public List<Card> buyCard() {
        List<Card> cardList = new ArrayList<Card>();
        for(int i = 1; i <= 13; i++) {
            for(int j = 0; j < 4; j++){
                Card card = new Card(suits[j], i);
                cardList.add(card);
            }
        }
        return cardList;
    }

    public void shuffle(List<Card> cardList){
        Random random = new Random();
        for(int i = cardList.size()-1; i > 0; i--){
            int index = random.nextInt(i + 1); // [0, i]，允许这张牌留在原位，洗牌才均匀
            swap(cardList,i,index);
        }
    }

    public void swap(List<Card> cardList,int i,int j){
        Card card = cardList.get(i);
        cardList.set(i, cardList.get(j));
        cardList.set(j, card);
    }

    public List<List<Card>> play(List<Card> cardList){
        List<Card> hand0 = new ArrayList<>();
        List<Card> hand1 = new ArrayList<>();
        List<Card> hand2 = new ArrayList<>();
        List<List<Card>> hand = new ArrayList<>();
        hand.add(hand0);
        hand.add(hand1);
        hand.add(hand2);

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 3; j++){
                Card card = cardList.remove(0);
                hand.get(j).add(card);
            }
        }

        return hand;
    }
}
