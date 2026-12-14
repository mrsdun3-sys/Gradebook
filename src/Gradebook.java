public class Gradebook {
    public static void main(String[] args) {
        String[] students = {"Avery", "Jordan", "Taylor"};

        // Each row holds one student's three assignment grades.
        int[][] grades = {
                {85, 90, 95},
                {75, 80, 85},
                {90, 95, 100}
        };

        System.out.println("Gradebook");

        for (int student = 0; student < grades.length; student++) {
            int total = 0;

            for (int score : grades[student]) {
                total += score;
            }

            double average = (double) total / grades[student].length;
            System.out.printf("%s: %.0f%%%n", students[student], average);
        }
    }
}