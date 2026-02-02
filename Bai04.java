package Session07;

public class Bai04 {

    static class ClassRoom {
        private static double classFund = 0;
        private String studentName;

        public ClassRoom(String studentName) {
            this.studentName = studentName;
        }
        public void contribute(double amount) {
            if (amount <= 0) {
                System.out.println("Số tiền không hợp lệ");
                return;
            }
            classFund += amount;
            System.out.println(studentName + " đóng " + amount + " vào quỹ lớp");
        }
        public static void showClassFund() {
            System.out.println("Tổng quỹ lớp hiện tại: " + classFund);
        }
    }
    public static void main(String[] args) {
        ClassRoom s1 = new ClassRoom("Nguyen Van A");
        ClassRoom s2 = new ClassRoom("Tran Thi B");
        ClassRoom s3 = new ClassRoom("Le Van C");
        s1.contribute(100000);
        s2.contribute(150000);
        s3.contribute(200000);
        ClassRoom.showClassFund();
    }
}
