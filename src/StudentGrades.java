public class StudentGrades {

    public static double calculateAverage(int[] scores) {

        // Check for null
        if(scores == null) {
            throw new IllegalArgumentException("Scores array cannot be null.");
        }

        // Check for empty array
        if(scores.length == 0) {
            throw new IllegalArgumentException("Scores array cannot be empty.");
        }

        int total = 0;

        // Validate each score
        for(int score : scores) {
            if (score < 0) {
                throw new IllegalArgumentException("Score cannot be less than 0.");
            }

            if (score > 100) {
                throw new IllegalArgumentException("Score cannot be greater than 100.");
            }

            total += score;
        }

        // Calculate average
        double average = (double) total / scores.length;

        // Check significant failure
        if (average < 40) {
            throw new FailedSignificantlyException(
                    "Student average is " + average +
                            ", which is a significant failure."
            );
        }

        return average;
    }

}