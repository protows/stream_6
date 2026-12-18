package stream.v2.stream_v5;
import java.util.Collection;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.List;
public class Candy {
    //название
    final String name;
    //производитель
    final String producer;
    //цена
    final int price;
    //проданное количество
    final int amountSold;
    //другие варианты названия
    final Set<String> alternateNames;

    public Candy(String name, String producer, int price, int amountSold, Collection<String> alternateNames) {
        this.name = name;
        this.producer = producer;
        this.price = price;
        this.amountSold = amountSold;
        this.alternateNames = Set.copyOf(alternateNames);
    }

    public static int compareByName(Candy c1, Candy c2) {
        return c1.name.compareTo(c2.name);
    }
}


class CandyBox {
    final String boxTitle;
    final List<Candy> candies;
    final long numberOfCandies;

    private static final List<String> prohibitedProducers = List.of("Рахат");

    //добавьте конструктор
    public CandyBox(String boxTitle, List<Candy> candies){
        this.boxTitle = boxTitle;
        this.candies = List.copyOf(candies);
        this.numberOfCandies = this.candies.size(); 
    }

    public static boolean isProducerAllowed(Candy candy) {
        //добаьте тело метода
         return !prohibitedProducers.contains(candy.producer);

    }

    public void printContent() {
        System.out.println("Набор " + boxTitle
                + ", содержит " + numberOfCandies + " конфет");
        candies.forEach(candy ->
                System.out.println(candy.name + " производства " + candy.producer + ", цена: " + candy.price));
    }
}

class CandyBoxesStore {
    public static void main(String[] args) {
        Candy candy1 = new Candy("Рахат", "Рахат", 140, 4, Set.of("Рафаэлло", "Қарақұм"));
        Candy candy2 = new Candy("Шокобар", "Баян Сұлу", 160, 2, Set.of("Шоко", "Баян"));
        Candy candy3 = new Candy("Ақ Тілегім", "Рахат", 220, 5, Set.of("Ақ тілегім", "Ақ тілек"));
        Candy candy4 = new Candy("Тайжану", "Баян Сұлу", 70, 12, Set.of("ТАЙЖАНУ"));

        List<Candy> candies = List.of(candy1, candy2, candy3, candy4);

        //добавьте код здесь
        List<Candy> candiesForBox = candies.stream()
        .filter(CandyBox::isProducerAllowed)
        .map(candy -> new Candy(candy.name, candy.producer, candy.price - 5,
                candy.amountSold, candy.alternateNames))
        .sorted(Candy::compareByName)
        .collect(Collectors.toList());
                

        CandyBox candyBox = new CandyBox("С Новым Годом", candiesForBox);

        candyBox.printContent();
    }
}