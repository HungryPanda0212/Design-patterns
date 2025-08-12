package observer;

import java.util.ArrayList;

public class NewsPaper  implements Subject{

    private ArrayList<Observer> observersList ;
    private String news;

    NewsPaper(){
        this.observersList = new ArrayList<>();
        System.out.println("observer list : " + this.observersList);

    }
    @Override
    public void addObserver(Observer observer) {
 this.observersList.add(observer);
        System.out.println("observer added  : " + this.observersList+"obersr"+observer);

    }

    @Override
    public void deleteObserver(Observer observer) {
        this.observersList.remove(observer);

    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observersList) {
            observer.update(news);
        }

    }

    public void setNews(String news) {
        this.news = news;
        System.out.println("setting news : " + this.news);

        notifyObservers();
    }
}
