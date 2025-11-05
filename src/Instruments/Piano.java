package Instruments;

public class Piano implements Playable {
    @Override
    public void play() {
        System.out.println("Spiller klaver: Plink plink!");
    }
}
