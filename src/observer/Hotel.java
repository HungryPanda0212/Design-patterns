package observer;

public class Hotel implements Observer{
    private String news;

    @Override
    public void update(String message) {
        this.news = message;
        System.out.println("Hotel  received newspaper: " + message);
    }
}
