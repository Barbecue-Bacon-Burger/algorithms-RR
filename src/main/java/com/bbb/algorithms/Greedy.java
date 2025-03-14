package com.bbb.algorithms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Greedy {
    private final int countOfStates;
    private final Set<String> uniqueElements = new HashSet<>();
    private final Map<String, List<String>> radioStations;

    public Greedy(Map<String, List<String>> table) {
        this.radioStations = table;
        this.countOfStates = setCountOfStates();
    }

    private int setCountOfStates() {
        for (List<String> list : radioStations.values()) {
            uniqueElements.addAll(list);
        }
        int uniqueElementCount = uniqueElements.size();
        uniqueElements.clear();
        return uniqueElementCount;
    }

    public List<String> setCover() {
        List<String> stationsList = new ArrayList<>(this.radioStations.keySet());
        List<String> suitableStations = new ArrayList<>();

        while (this.uniqueElements.size() < this.countOfStates) {
            String currentStation = getMostStates(stationsList);
            uniqueElements.addAll(this.radioStations.get(currentStation));
            suitableStations.add(currentStation);
            stationsList.remove(currentStation);
        }
        return suitableStations;
    }

    private String getMostStates(List<String> stations) {
        String mostUncoveredStatesKey = "";
        int mostUncoveredStatesCount = 0;

        int currentUncoveredCount;

        for (String station : stations) {
            List<String> states = this.radioStations.get(station);
            currentUncoveredCount = 0;
            for (String state : states) {
                if (!this.uniqueElements.contains(state)) {
                    currentUncoveredCount++;
                }
            }
            if (currentUncoveredCount > mostUncoveredStatesCount) {
                mostUncoveredStatesKey = station;
                mostUncoveredStatesCount = currentUncoveredCount;
            }
        }
        return mostUncoveredStatesKey;
    }
}
