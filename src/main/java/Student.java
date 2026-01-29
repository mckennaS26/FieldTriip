public class Student {

    // Instance variables
    private String name;
    private double paid;

    public Student(String name) {
        // TODO
        this.name = name;
        paid = 0.0;
    }

    public String getName() {
        // TODO
        return name;
    }

    public double getPaid() {
        // TODO
        return paid;
    }

    public void addPayment(double amount) {
        // TODO
        paid += amount;
    }
}