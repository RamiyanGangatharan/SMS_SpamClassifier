package org.example.data;

import java.util.List;

public class DataSplit {

    private List<SMS> training;
    private List<SMS> testing;

    public DataSplit(List<SMS> training, List<SMS> testing) {
        this.training = training;
        this.testing = testing;
    }

    public List<SMS> getTraining() {
        return List.of();
    }

    public List<SMS> getTesting() {
        return List.of();
    }
}