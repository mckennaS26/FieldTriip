import java.util.ArrayList;

public class TripRoster {

    // Instance variables (DO NOT MODIFY)
    private ArrayList<Student> roster;
    private int capacity;

    public TripRoster(int capacity) {
        // TODO
        roster = new ArrayList<>();
        this.capacity = capacity;
    }

    public int getCount() {
        // TODO
        return roster.size();
    }

    public String addStudent(String name) {
        // TODO
        if(name == null){
            return "Invalid Name";
        }else if (getCount() == capacity){
            return "Roster Full";
        }
        for(Student s : roster) {
            if (s.getName().equals(name)) {
                return "Duplicate Student";
            }


        }
        roster.add(new Student(name));
        return "Added " + name;
    }

    public String removeStudent(String name) {
        // TODO
        int i = -1;
        for(Student s : roster){
            if(s.getName().equals(name)){
                i =  roster.indexOf(name);
            }else{
                 return "Student Not Found";
            }

            roster.remove(i);
            return "Removed " + name;
        }

        return null;
    }

    public Student findStudent(String name) {
        // TODO
        for(Student s : roster){
            if(s.getName().equals(name)){
                return s;
            }

        }
        return null;
    }

    public String applyPayment(Payment payment) {
        // TODO

        if(payment.getAmount() <= 0){
            return "Invalid Payment";
        }
        Student s = findStudent(payment.getStudentName());
        if(s == null){
            return "Student Not Found";
        }
        s.addPayment(payment.getAmount());
        return "Paid " + s.getName() + " $" + payment.getAmount() + ", total $" + s.getPaid();
    }

    public double getTotalPaid() {
        // TODO
        double sum = 0;
        for(Student s : roster){
            sum += s.getPaid();
        }
        return sum;
    }

    public boolean allStudentsPaid(double costPerStudent) {
        // TODO
        return false;
    }

    public void clear() {
        // TODO
        roster.clear();
    }
}
