package com.ontariotechu.sofe3980U;

import java.io.FileReader;
import java.util.List;
import com.opencsv.*;

public class App 
{
    public static void main(String[] args)
    {
        String filePath = "model_1.csv";

        FileReader filereader;
        List<String[]> allData;

        try {
            filereader = new FileReader(filePath);
            CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
            allData = csvReader.readAll();
        }
        catch(Exception e){
            System.out.println("Error reading the CSV file");
            return;
        }

        // Variables
        double bce = 0;
        int TP = 0, TN = 0, FP = 0, FN = 0;
        int n = 0;

        // Loop through data
        for (String[] row : allData) {
            double y_true = Double.parseDouble(row[0]);
            double y_pred = Double.parseDouble(row[1]);

            // Avoid log(0)
            double epsilon = 1e-10;
            y_pred = Math.max(epsilon, Math.min(1 - epsilon, y_pred));

            // BCE
            bce += y_true * Math.log(y_pred) + (1 - y_true) * Math.log(1 - y_pred);

            // Binary prediction
            int pred = (y_pred >= 0.5) ? 1 : 0;

            // Confusion matrix
            if (pred == 1 && y_true == 1) TP++;
            else if (pred == 1 && y_true == 0) FP++;
            else if (pred == 0 && y_true == 0) TN++;
            else if (pred == 0 && y_true == 1) FN++;

            n++;
        }

        // Final calculations
        bce = -bce / n;

        double accuracy = (TP + TN) / (double)(TP + TN + FP + FN);
        double precision = TP / (double)(TP + FP);
        double recall = TP / (double)(TP + FN);
        double f1 = 2 * (precision * recall) / (precision + recall);

        // Print results
        System.out.println("BCE = " + bce);

        System.out.println("Confusion matrix");
        System.out.println("\t\t y=1\t y=0");
        System.out.println("y^=1\t " + TP + "\t " + FP);
        System.out.println("y^=0\t " + FN + "\t " + TN);

        System.out.println("Accuracy = " + accuracy);
        System.out.println("Precision = " + precision);
        System.out.println("Recall = " + recall);
        System.out.println("F1 Score = " + f1);
    }
}