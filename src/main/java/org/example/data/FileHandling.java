package org.example.data;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandling {

    public List<SMS> readCSV(String file) {

        List<SMS> messages = new ArrayList<>();

        int totalRows = 0;
        int skippedRows = 0;

        try (CSVReader reader = new CSVReader(new FileReader(file))) {

            String[] row;

            while ((row = reader.readNext()) != null) {
                totalRows++;

                if (row.length != 2 && totalRows <= 20) {
                    System.out.println(
                            "Record: " + totalRows +
                                    " | Columns: " + row.length +
                                    " | Label: " + row[0] +
                                    " | Message: " + row[1]
                    );
                }

                if (row.length < 2) {
                    skippedRows++;
                    continue;
                }

                messages.add(new SMS(row[0], row[1]));
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println("Rows read: " + totalRows);
        System.out.println("Rows skipped: " + skippedRows);
        System.out.println("SMS objects created: " + messages.size());

        return messages;
    }

    public void writeCSV(String file, List<SMS> messages) {

        try (CSVWriter writer = new CSVWriter(new FileWriter(file))) {
            writer.writeNext(new String[]{"label", "message"});
            for (SMS sms : messages) { writer.writeNext(new String[]{ sms.getLabel(), sms.getMessage() }); }
        }
        catch (IOException e) { e.printStackTrace(); }
    }
}