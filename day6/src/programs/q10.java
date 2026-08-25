package programs;

public class q10 {

    public static void main(String[] args) {
        int[] marks = {70, 80, 75, 90};
        int[] prefixSum = new int[marks.length];
        prefixSum[0] = marks[0];
        for (int i = 1; i < marks.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + marks[i];
        }
        int totalMarks = prefixSum[3];
        System.out.println("Total marks in 4 tests = " + totalMarks);
    }
}