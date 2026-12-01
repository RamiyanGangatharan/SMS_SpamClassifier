package org.example.machinelearning;

import org.example.data.SMS;

import java.util.List;
import java.util.Set;

public class Vocabulary {

    private Set<String> vocabulary;

    public Vocabulary() {
    }

    public void build(List<SMS> trainingData) {
    }

    public boolean contains(String word) {
        return false;
    }

    public int size() {
        return 0;
    }

    public Set<String> getWords() {
        return Set.of();
    }
}