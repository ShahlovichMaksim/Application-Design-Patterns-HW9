package Facade;

public class TV {
    private boolean on = false;
    private int channel = 1;

    public void turnOn()  { on = true;  System.out.println("[TV] Включён"); }
    public void turnOff() { on = false; System.out.println("[TV] Выключен"); }
    public void setChannel(int ch) {
        channel = ch;
        System.out.println("[TV] Канал: " + ch);
    }
    public void setInput(String input) {
        System.out.println("[TV] Вход переключён на: " + input);
    }
}
