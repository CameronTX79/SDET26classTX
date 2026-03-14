package org.example.week5.Proj314;

public class ScoreArray {
    public static void main(String[] args) {
        //Create an array to store the scores of six students in a class. Use a loop to count and print
        //how many scores are above 80
            // 1. Create an array to store the scores of six students.
        int[] studentScores = {76, 21, 99, 63, 86, 89};

            // Initialize a counter for scores above 80
            int countAbove80 = 0;

            // 2. Use a loop (for-each loop is concise for this purpose)
            for (int score : studentScores) {
                // 3. Check if the current score is above 80
                if (score > 80) {
                    // If it is, increment the counter
                    countAbove80++;
                }
            }

            // 4. Print the result
            System.out.println("The scores are: " + java.util.Arrays.toString(studentScores));
            System.out.println("Number of scores above 80: " + countAbove80);
        }
    }


