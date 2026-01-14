import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        SafeLockNoLoop safe = new SafeLockNoLoop();
        File dialRotationsTextFile = new File("input/dial_rotations.txt");

        try (Scanner myReader = new Scanner(dialRotationsTextFile)) {
            while (myReader.hasNextLine()){
                String data = myReader.nextLine();
                safe.makeRotations(data);
                System.out.printf("The dial is rotated %s to point at %d\n", data, safe.dialPositions);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
        }

        System.out.printf("Number of changes: %d\n", safe.numberOfChanges);
        System.out.printf("The number of times the dial STOPPED at zero: %d\n", safe.stoppedAtZeroCounter);
        System.out.printf("The number of times the dial PASSED from zero: %d\n", safe.passedToZeroCounter);
    }
}
