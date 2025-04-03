package com.bbb.algorithms;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Greedy {
    private final long countOfStates;
    private final Set<String> coveredStates = new HashSet<>();
    private final Map<String, List<String>> radioStations;

    public Greedy(Map<String, List<String>> table) {
        this.radioStations = table;
        this.countOfStates = setCountOfStates();
    }

    public List<String> setCover() {
        List<String> stationsList = new ArrayList<>(radioStations.keySet());
        List<String> suitableStations = new ArrayList<>();

        while (coveredStates.size() < countOfStates) {
            String currentStation = getMostStates(stationsList);
            if (currentStation == null) {
                break;
            }
            coveredStates.addAll(radioStations.get(currentStation));
            suitableStations.add(currentStation);
            stationsList.remove(currentStation);
        }
        return suitableStations;
    }

    private String getMostStates(List<String> stations) {
        String mostUncoveredStatesKey = null;
        int mostUncoveredStatesCount = 0;

        int currentUncoveredCount;

        for (String station : stations) {
            List<String> states = radioStations.get(station);
            currentUncoveredCount = 0;
            for (String state : states) {
                if (!coveredStates.contains(state)) {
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

    private long setCountOfStates() {
        return radioStations.values().stream()
                .flatMap(List::stream)
                .distinct()
                .count();
    }
}
