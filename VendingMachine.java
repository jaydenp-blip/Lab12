public class VendingMachine {

    private int cokeCans = 0;
    private int drPepperCans = 0;
    private int capacity = 0;
    private int dollarsTaken = 0;
    private int faygoCans = 0;

    public VendingMachine(int capacity) {
        this.capacity = capacity;
    }
    
    public void restock(int cokeCans, int drPepperCans, int faygoCans) {
        if (this.cokeCans + this.drPepperCans + this.faygoCans +
                cokeCans + drPepperCans + faygoCans > capacity) {
            System.out.println("Restock failed! Too many cans!");
            return;
        }
        this.cokeCans += cokeCans;
        this.drPepperCans += drPepperCans;
        this.faygoCans += faygoCans;
    }

    private boolean dollarIsUsed(Dollar dollar) {
        if (dollar.shredded()) {
            System.out.println("That dollar's already used!");
            return true;
        }
        return false;
    }

    public DrPepper buyDrPepper(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (drPepperCans <= 0) {
            System.out.println("There are no Dr Pepper cans remaining!");
            return null;
        }

        dollar.shred();
        drPepperCans -= 1;
        dollarsTaken += 1;
        return new DrPepper();
    }

    public Faygo buyFaygo(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (faygoCans <= 0) {
            System.out.println("There are no Faygo cans remaining!");
            return null;
        }

        dollar.shred();
        drPepperCans -= 1;
        dollarsTaken += 1;
        return new Faygo();
    }

    public Coke buyCoke(Dollar dollar) {
        if (dollarIsUsed(dollar)) {
            return null;
        }
        if (cokeCans <= 0) {
            System.out.println("There are no cans of Coke remaining!");
            return null;
        }

        dollar.shred();
        cokeCans -= 1;
        dollarsTaken += 1;
        return new Coke();
    }

    @Override
    public String toString() {
        return String.format(
            "VendingMachine with %d cans of Dr. Pepper, " +
            "%d cans of Coca-Cola, " + "%d cans of Faygo and a capacity of %d.\n" +
            "It has shredded %d dollars.",
                drPepperCans, cokeCans, faygoCans, capacity, dollarsTaken);
    }
}
