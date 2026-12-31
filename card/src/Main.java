import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CardDemo carddemo = new CardDemo();
        List<Card> cardList= carddemo.buyCard();
        carddemo.shuffle(cardList);
        System.out.println(cardList);

        List<List<Card>> card = carddemo.play(cardList);
        for(int i = 0; i < card.size(); i++){
            System.out.println("第" + (i + 1) + "的人的牌：" + card.get(i));
        }
    }
}
