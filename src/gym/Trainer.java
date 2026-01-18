package gym;

public class Trainer extends Staff {

    private String specialty;

    public Trainer(String name, double salary, String specialty) {
        super(name, salary);
        this.specialty = specialty;
    }

    @Override
    public void work() {
        System.out.println("Trainer is training clients");
    }

    public void train() {
        System.out.println("Trainer specializes in " + specialty);
    }

    @Override
    public String toString() {
        return super.toString() + ", Specialty: " + specialty;
    }
}
