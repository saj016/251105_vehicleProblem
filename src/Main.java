import Instruments.Drums;
import Instruments.Guitar;
import Instruments.Piano;
import Instruments.Playable;
import Vehicles.Car;
import Vehicles.Honk;
import Vehicles.Motorbike;
import Vehicles.Vehicle;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Playable p1 = new Guitar();
        Playable p2 = new Piano();
        Playable p3 = new Drums();

        Playable[] playables = new Playable[3];
        playables[0] = p1;
        playables[1] = p2;
        playables[2] = p3;

        for (int i = 0; i < playables.length; i++) {
            playables[i].play();
        }

        System.out.println("\n\n---- Vehicles -----");

        Vehicle v1 = new Car();
        Vehicle v2 = new Motorbike();

        Vehicle[] vehicles = new Vehicle[2];
        vehicles[0] = v1;
        vehicles[1] = v2;

        v2.drive();

        for(int i = 0; i < vehicles.length; i++) {
            vehicles[i].startEngine();
            vehicles[i].drive();
            if (vehicles[i] instanceof Honk) {
                ((Honk) vehicles[i]).honk();
            }
            System.out.println();
        }
    }
}