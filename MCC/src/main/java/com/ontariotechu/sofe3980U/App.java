package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;
import com.opencsv.*;

public class App 
{
    public static void main(String[] args)
    {
        String filePath = "model.csv";

        FileReader filereader;
        List<String[]> allData;

        try {
            filereader = new FileReader(filePath);
            CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
            allData = csvReader.readAll();
        }
        catch(Exception e){
            System.out.println("Error reading CSV file");
            return;
        }

        double ce = 0;
        int[][] matrix = new int[5][5];
        int n = 0;

        for (String[] row : allData) {
            int actual = Integer.parseInt(row[0]); // 1–5

            double[] probs = new double[5];
            for (int i = 0; i < 5; i++) {
                probs[i] = Double.parseDouble(row[i + 1]);
            }

            // Prediction (argmax)
            int predicted = 0;
            double max = probs[0];

            for (int i = 1; i < 5; i++) {
                if (probs[i] > max) {
                    max = probs[i];
                    predicted = i;
                }
            }

            // Cross Entropy
            double epsilon = 1e-10;
            ce += Math.log(Math.max(probs[actual - 1], epsilon));

            // Confusion matrix
            matrix[predicted][actual - 1]++;

            n++;
        }

        ce = -ce / n;

        // Print results
        System.out.println("CE = " + ce);

        System.out.println("Confusion matrix");
        System.out.println("\t y=1\ty=2\ty=3\ty=4\ty=5");

        for (int i = 0; i < 5; i++) {
            System.out.print("y^=" + (i+1) + "\t");
            for (int j = 0; j < 5; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }
    }
}