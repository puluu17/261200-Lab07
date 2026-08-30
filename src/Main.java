import java.util.Scanner;
public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    try {
        System.out.print("Enter scores (comma-separated): ");
        String input = scanner.nextLine();

        String[] scoreStrings = input.split(",");

        int[] scores = new int[scoreStrings.length];

        for (int i = 0; i < scoreStrings.length; i++) {
            scores[i] = Integer.parseInt(scoreStrings[i].trim());
        }

        double average = StudentGrades.calculateAverage(scores);
        System.out.println("Average score: " + average);

    } catch (NumberFormatException e) {
        System.out.println("Invalid input: Please enter a valid number for scores. "
                + e.getMessage());
    } catch (FailedSignificantlyException e) {
        System.out.println("Significant Failure: " + e.getMessage());
    } catch (IllegalArgumentException e) {
        System.out.println("Error: " + e.getMessage());
    } finally {
        scanner.close();
        System.out.println("Grade calculation process concluded.");
    }
}