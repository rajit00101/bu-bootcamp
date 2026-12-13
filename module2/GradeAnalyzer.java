import java.io.*; 
import java.util.ArrayList;
import java.nio.Buffer;
import java.nio.file.Files;
 
public class GradeAnalyzer {
    /*
    TODO:
    Read text file called scores.txt; each line one integer score (0 to 100). 
    Calculates average, highest, lowest score 
    Counts how many scores fall into each grade band: A (90 and above), B (80 to 89), C (70 to 79), D (60 to 69), F (below 60). 
    Handles empty files and invalid lines; print warning for each bad line
    Write formatted report to report.txt 
    Prints summary to terminal
    */
    static ArrayList<Integer> scores = new ArrayList<>();
    static String outputFile = "report.txt";
    static int CountA = 0;
    static int CountB = 0;
    static int CountC = 0;
    static int CountD = 0;
    static int CountE = 0;
    static int invalidCount = 0;

    public static void main(String[] args) {

        // Step 1: read scores from file

        scores = readScores("scores.txt");


        // Step 2: calculate statistics

        double avg = calculateAverage(scores);
        int lowest = Integer.MAX_VALUE;
        int highest = Integer.MIN_VALUE;

        for (int i = 0; i < scores.size(); i++) {
            if (highest < scores.get(i)) {
                highest = scores.get(i);
            }
            if (lowest > scores.get(i)) {
                lowest = scores.get(i);
            }
        }


        //Calculate grade bands
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) >= 90) {
                CountA += 1;
            }
            else if (scores.get(i) >= 80) {
                CountB += 1;
            }
            else if (scores.get(i) >= 70) {
                CountC += 1;
            }
            else if (scores.get(i) >= 60) {
                CountD += 1;
            }
            else {
                CountE += 1;
            }
        }


        // Step 3: write and print report

        writeReport(scores, avg, highest, lowest, outputFile);
         try (BufferedReader reader = new BufferedReader(new FileReader(outputFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        System.out.println(line);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid, skipping: " + line);
                    }
                }
            } catch (IOException e) {
                System.out.println("Unable to read file: " + e.getMessage());
            }
    } 
 
    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
        // your code here

        ArrayList<Integer> scores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new
            FileReader(filename))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        int value = Integer.parseInt(line.trim());
                        scores.add(value);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid, skipping: " + line);
                        invalidCount += 1;
                    }
                }
            } catch (IOException e) {
                System.out.println("Unable to read file: " + e.getMessage());
            }
        return scores;
    }
 
    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
        // your code here

        if (scores.isEmpty()) {
            return 0.0;
        }

        double avg = 0;
        for (int i = 0; i < scores.size(); i++) {
            avg += scores.get(i);
        }

        return avg = avg/scores.size();
    } 
 
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        // your code here
        String filename = outputFile;

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("========== GRADE ANALYSIS REPORT ==========");
            writer.newLine();
            writer.write(String.format("Total Grades Processed: %d%n", scores.size()));
            writer.write(String.format("Invalid Lines Skipped: %d%n", invalidCount));
            writer.newLine();
            writer.write(String.format("Average Score: %.2f%n", avg));
            writer.write(String.format("Higest Score: %d%n", high));
            writer.write(String.format("Lowest Score: %d%n", low));
            writer.newLine();
            writer.write("Grade Distribution:");
            writer.newLine();
            writer.write(String.format("A (90-100): %d%n", CountA));
            writer.write(String.format("B (80-89): %d%n", CountB));
            writer.write(String.format("C (70-79): %d%n", CountC));
            writer.write(String.format("D (60-69): %d%n", CountD));
            writer.write(String.format("F (below 60): %d%n", CountE));

        } catch (IOException e) {
            System.out.println("Unable to write file: " + e.getMessage());
        }
    }
} 