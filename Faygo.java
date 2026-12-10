public class Faygo{

    private static int cansCreated = 0;

    private int canNumber;

    public Faygo() {
        cansCreated += 1;
        canNumber = cansCreated;
    }

    @Override
    public String toString() {
        return String.format("The Michiganders Drink %d/%d",
                canNumber, cansCreated);
    }
}
