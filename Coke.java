/**
 * A class representing a can of Coca-Cola.
 */
public class Coke {
   private static int cansCreated = 0;

    private int canNumber;

    public Coke() {
        cansCreated += 1;
        canNumber = cansCreated;
    }

    @Override
    public String toString() {
        return "Coke: A delicious can of Coca-Cola";
    }
}
