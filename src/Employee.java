public class Employee {

    private int id;
    private String name;
    private String role;
    private int hours;
    private double rate;

    public Employee(int id, String name, String role, int hours, double rate) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.hours = hours;
        this.rate = rate;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getHours() {
        return hours;
    }

    public double getRate() {
        return rate;
    }

    public double getGrossPay() {
        return hours * rate;
    }
}
