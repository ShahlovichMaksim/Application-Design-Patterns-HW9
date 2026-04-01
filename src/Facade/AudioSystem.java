package Facade;

public class AudioSystem {
    private boolean on = false;
    private int volume = 10;

    public void turnOn()  { on = true;  System.out.println("[Аудио] Включена"); }
    public void turnOff() { on = false; System.out.println("[Аудио] Выключена"); }
    public void setVolume(int vol) {
        volume = vol;
        System.out.println("[Аудио] Громкость: " + vol);
    }
    public void volumeUp()   { setVolume(Math.min(volume + 5, 100)); }
    public void volumeDown() { setVolume(Math.max(volume - 5, 0)); }
}
