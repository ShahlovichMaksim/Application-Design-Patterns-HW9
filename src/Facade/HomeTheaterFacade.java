package Facade;

public class HomeTheaterFacade {
    private final TV           tv;
    private final AudioSystem  audio;
    private final DVDPlayer    dvd;
    private final GameConsole  console;

    public HomeTheaterFacade() {
        this.tv      = new TV();
        this.audio   = new AudioSystem();
        this.dvd     = new DVDPlayer();
        this.console = new GameConsole();
    }

    // 1 Смотреть фильм
    public void watchMovie(String title) {
        System.out.println("\n>> Подготовка к просмотру: " + title);
        tv.turnOn();
        tv.setInput("HDMI-1 (DVD)");
        dvd.turnOn();
        dvd.play(title);
        audio.turnOn();
        audio.setVolume(30);
    }

    // 2 Выключить всё
    public void shutDown() {
        System.out.println("\n>> Выключение системы");
        dvd.stop();
        dvd.turnOff();
        console.turnOff();
        audio.turnOff();
        tv.turnOff();
    }

    // 3 Запуск игровой консоли
    public void startGaming(String game) {
        System.out.println("\n>> Запуск игровой сессии: " + game);
        tv.turnOn();
        tv.setInput("HDMI-2 (Console)");
        console.turnOn();
        console.launchGame(game);
        audio.turnOn();
        audio.setVolume(40);
    }

    // 4 Слушать музыку
    public void listenToMusic() {
        System.out.println("\n>> Режим музыки");
        tv.turnOn();
        tv.setInput("AUX (Audio)");
        audio.turnOn();
        audio.setVolume(25);
    }

    // Регулировка громкости через фасад
    public void volumeUp()   { audio.volumeUp(); }
    public void volumeDown() { audio.volumeDown(); }

    // Пауза / возобновление DVD
    public void pauseMovie()  { dvd.pause(); }
    public void resumeMovie(String title) { dvd.play(title); }
}