package Instruments;

public class Guitar implements Playable {
    @Override
    public void play() { // egen måde at opfylde kontrakten
        System.out.println("Spiller guitar: Strum strum!");

    }
}
