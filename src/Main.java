import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        PayrollSystem payroll = new PayrollSystem();

        try {
            File file = new File("src/employees.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String role = data[2];
                int hours = Integer.parseInt(data[3]);
                double rate = Double.parseDouble(data[4]);

                Employee emp = new Employee(id, name, role, hours, rate);
                payroll.addEmployee(emp);
            }

            sc.close();

            payroll.printToConsole();
            payroll.exportToCSV("payroll_report.csv");

        } catch (Exception e) {
            System.out.println("❌ Error reading employees.txt");
            e.printStackTrace();
        }
    }
}


