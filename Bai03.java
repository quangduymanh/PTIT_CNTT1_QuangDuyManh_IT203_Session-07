package Session07;

public class Bai03 {

    static class ScoreUtils {
        public static boolean checkPass(double score) {
            return score >= 5.0;
        }
        public static double calculateAverage(double[] scores) {
            double sum = 0;
            for (double score : scores) {
                sum += score;
            }
            return sum / scores.length;
        }
    }
    public static void main(String[] args) {
        double[] scores = {6.5, 8.0, 4.5};
        System.out.println("Danh sách điểm:");
        for (double s : scores) {
            System.out.print(s + " ");
        }
        double avg = ScoreUtils.calculateAverage(scores);
        System.out.println("\n\n>> Kết quả xử lý:");
        System.out.printf("- Điểm trung bình cả lớp: %.2f\n", avg);
        for (double s : scores) {
            String result = ScoreUtils.checkPass(s) ? "Đạt" : "Trượt";
            System.out.println("- Điểm " + s + ": " + result);
        }
    }
}
