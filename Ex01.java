public class Ex01 {
    public static class Student {
        public String studentId;
        public String student_name;
        public String date;
        public double avgScore;

        public Student(String studentId, String student_name, String date, double avgScore) {
            this.studentId = studentId;
            this.student_name = student_name;
            this.date = date;
            this.avgScore = avgScore;
        }

        public void printInfo() {
            System.out.println("Mã sinh viên: " + this.studentId);
            System.out.println("Họ và tên: " + this.student_name);
            System.out.println("Năm sinh: " + this.date);
            System.out.println("Điểm trung bình: " + this.avgScore);
        }
    }

    public static void main(String[] args) {
        Student sv01 = new Student("SV01", "Nguyễn Văn A", "2006", 8.0);
        Student sv02 = new Student("SV02", "Trần Trí Dương", "2006", 7.0);
        sv01.printInfo();
        System.out.println();
        sv02.printInfo();
    }
}
