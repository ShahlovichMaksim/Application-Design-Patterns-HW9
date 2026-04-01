package Facade;

public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade theater = new HomeTheaterFacade();

        theater.watchMovie("Интерстеллар");
        theater.volumeUp();
        theater.pauseMovie();
        theater.resumeMovie("Интерстеллар");
        theater.shutDown();

        theater.startGaming("The Last of Us");
        theater.volumeDown();
        theater.shutDown();

        theater.listenToMusic();
        theater.shutDown();
    }
}