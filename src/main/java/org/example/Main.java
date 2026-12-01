package org.example;

import org.example.data.FileHandling;
import org.example.preprocessing.DataCleaner;
import org.example.data.SMS;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // NOTE: used ChatGPT for the class names and file/method structure
        FileHandling fileHandler = new FileHandling();
        DataCleaner dataCleaner = new DataCleaner();

        List<SMS> messages = fileHandler.readCSV("src/resources/sms_spam_collection.csv");
        List<SMS> cleanMessages = new ArrayList<>();

        for (SMS sms : messages) {
            String cleanedMessage = dataCleaner.clean(sms.getMessage());
            cleanMessages.add( new SMS(sms.getLabel(), cleanedMessage));
        }

        System.out.println("Original: " + messages.size());
        System.out.println("Cleaned: " + cleanMessages.size());

        fileHandler.writeCSV("src/resources/clean_data.csv", cleanMessages);
    }
}