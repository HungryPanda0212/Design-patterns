package observer;

public class ObserverPattern {
    public static void main(String[] args) {
        NewsPaper hinduNewsPaper = new NewsPaper();

         Hospital hospital = new Hospital();
         Hotel hotel = new Hotel();

        hinduNewsPaper.addObserver(hospital);
        hinduNewsPaper.addObserver(hotel);

        hinduNewsPaper.setNews("Breaking News: Observer Pattern in Java!");
        hinduNewsPaper.setNews("More News: Design Patterns Simplified.");
    }
}
