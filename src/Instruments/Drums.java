package Instruments;

public class Drums implements Playable {
    @Override
    public void play() {
        System.out.println("Spiller trommer: Bum! Bum!");
    }
}
