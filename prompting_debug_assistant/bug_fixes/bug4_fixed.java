public class bug4_fixed {
    public static void main(String[] args) {
        int[] scores = {80, 90, 75, 100, 85};
        int total = 0;

        // Intended: add up all scores in the array
        for (int i = 0; i < scores.length; i++) {
            total += scores[i];
        }

        double average = (double) total / scores.length;
        System.out.println("Average score: " + average);
    }
}
