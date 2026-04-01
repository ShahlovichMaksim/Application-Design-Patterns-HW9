package Facade;

public class DVDPlayer {
    private boolean on = false;

    public void turnOn()  { on = true;  System.out.println("[DVD] Включён"); }
    public void turnOff() { on = false; System.out.println("[DVD] Выключен"); }
    public void play(String title) { System.out.println("[DVD] Воспроизведение: " + title); }
    public void pause()  { System.out.println("[DVD] Пауза"); }
    public void stop()   { System.out.println("[DVD] Стоп"); }
}
