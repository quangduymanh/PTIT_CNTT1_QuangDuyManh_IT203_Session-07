package Session07;

public class Bai01 {
    static class Student {
        private String studentId;
        private String studentName;
        private static int totalStudent = 0;

        public Student(String studentId, String studentName) {
            this.studentId = studentId;
            this.studentName = studentName;
            totalStudent++;
        }
        public void showInfo() {
            System.out.println("Mã SV: " + studentId + ", Tên SV: " + studentName);
        }
        public static void showTotalStudent() {
            System.out.println("Tổng số sinh viên đã tạo: " + totalStudent);
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student("SV001", "Nguyen Van A");
        Student s2 = new Student("SV002", "Tran Thi B");
        Student s3 = new Student("SV003", "Le Van C");
        s1.showInfo();
        s2.showInfo();
        s3.showInfo();
        Student.showTotalStudent();
    }
}
