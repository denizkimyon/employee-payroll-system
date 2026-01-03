import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class PayrollSystem {

    private ArrayList<Employee> employees = new ArrayList<>();

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void printToConsole() {
        System.out.println("\n---- PAYROLL REPORT ----");
        for (Employee e : employees) {
            System.out.printf(
                    "%d | %s | %s | Gross Pay: $%.2f%n",
                    e.getId(),
                    e.getName(),
                    e.getRole(),
                    e.getGrossPay()
            );
        }
    }

    public void exportToCSV(String fileName) {
        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("ID,Name,Role,Hours,Rate,GrossPay\n");

            for (Employee e : employees) {
                writer.write(
                        e.getId() + "," +
                                e.getName() + "," +
                                e.getRole() + "," +
                                e.getHours() + "," +
                                e.getRate() + "," +
                                e.getGrossPay() + "\n"
                );
            }

            System.out.println("\n✅ payroll_report.csv created successfully.");

        } catch (IOException e) {
            System.out.println("❌ Error writing CSV file.");
            e.printStackTrace();
        }
    }
}
