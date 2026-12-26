public class Animal extends Organism {
    private double eatingNeed;

    public Animal(double initialSize, double growthRate, double eatingNeed) {
        super(initialSize, growthRate);
        this.eatingNeed = eatingNeed;
    }

    public void displayAnimal() {
        System.out.println("Initial Size: " + initialSize);
        System.out.println("Growth Rate: " + growthRate);
        System.out.println("Eating Need: " + eatingNeed);
    }
}
