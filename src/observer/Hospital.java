package observer;

public class Hospital implements Observer{
    private String news;

    @Override
    public void update(String news) {
        this.news = news;
        System.out.println("Hospital  received news: " + news);
    }
}
