package gym;

public class Cleaner extends Staff {

    private String shift;

    public Cleaner(String name, double salary, String shift) {
        super(name, salary);
        this.shift = shift;
    }

    @Override
    public void work() {
        System.out.println("Cleaner is cleaning the gym");
    }

    public void clean() {
        System.out.println("Cleaner works on " + shift + " shift");
    }

    @Override
    public String toString() {
        return super.toString() + ", Shift: " + shift;
    }
}
