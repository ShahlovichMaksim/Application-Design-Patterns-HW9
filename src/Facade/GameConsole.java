package Facade;

public class GameConsole {
    private boolean on = false;

    public void turnOn()  { on = true;  System.out.println("[Консоль] Включена"); }
    public void turnOff() { on = false; System.out.println("[Консоль] Выключена"); }
    public void launchGame(String game) { System.out.println("[Консоль] Запуск игры: " + game); }
}
