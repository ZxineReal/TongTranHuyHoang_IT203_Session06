import java.text.NumberFormat;

public class Ex04 {
    public static class Employee {
        NumberFormat nf = NumberFormat.getNumberInstance();
        private String employeeId;
        private String employeeName;
        private double salary;

        public Employee() {
        }

        public Employee(String employeeId, String employeeName) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
        }

        public Employee(String employeeId, String employeeName, double salary) {
            this.employeeId = employeeId;
            this.employeeName = employeeName;
            this.salary = salary;
        }

        public void printInfo() {
            System.out.println("Mã nhân viên: " + this.employeeId);
            System.out.println("Họ và tên: " + this.employeeName);
            System.out.println("Lương: " + nf.format(this.salary));
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Employee e1 = new Employee();
        Employee e2 = new Employee("E2", "Nguyễn Văn A");
        Employee e3 = new Employee("e3", "Trần Trí Dương", 3000000);

        e1.printInfo();
        e2.printInfo();
        e3.printInfo();
    }
}
