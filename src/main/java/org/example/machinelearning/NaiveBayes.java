package org.example.machinelearning;

import org.example.data.SMS;

import java.util.List;
import java.util.Map;

public class NaiveBayes {

    private Map<String, Integer> spamWordCounts;
    private Map<String, Integer> hamWordCounts;

    private int spamCount;
    private int hamCount;

    private int spamTotalWords;
    private int hamTotalWords;

    private Vocabulary vocabulary;

    public NaiveBayes() {
    }

    public void train(List<SMS> trainingData) {
    }

    public String predict(String message) {
        return message;
    }

    private double calculateSpamProbability(String word) {
        return 0;
    }

    private double calculateHamProbability(String word) {
        return 0;
    }

    private double calculateSpamScore(List<String> tokens) {
        return 0;
    }

    private double calculateHamScore(List<String> tokens) {
        return 0;
    }
}
