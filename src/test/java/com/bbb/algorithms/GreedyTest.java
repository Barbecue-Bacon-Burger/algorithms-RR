package com.bbb.algorithms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class GreedyTest {
    private Map<String, List<String>> stations;

    @BeforeEach
    void setUp() {
        stations = new HashMap<>();
    }

    @Test
    void emptyInputTest() {
        Greedy greedy = new Greedy(stations);

        List<String> selectedStations = greedy.findStationsForFullCoverage();

        assertTrue(selectedStations.isEmpty());
    }

    @Test
    void stationsWithoutStatesTest() {
        stations.put("station1", Arrays.asList());
        stations.put("station2", Arrays.asList());
        stations.put("station3", Arrays.asList());
        Greedy greedy = new Greedy(stations);

        List<String> selectedStations = greedy.findStationsForFullCoverage();

        assertTrue(selectedStations.isEmpty());
    }

    @Test
    void doFullCoverageTest() {
        stations.put("station1", Arrays.asList("state1", "state2", "state3"));
        stations.put("station2", Arrays.asList("state2", "state4"));
        stations.put("station3", Arrays.asList("state3", "state5"));
        stations.put("station4", Arrays.asList("state4", "state5", "state6"));
        Greedy greedy = new Greedy(stations);

        List<String> selectedStations = greedy.findStationsForFullCoverage();
        Set<String> coveredStates = coverageOfStations(selectedStations, stations);
        Set<String> allStates = unionOfAllStates(stations);

        assertEquals(allStates, coveredStates);
    }

    @Test
    void singleStationCoversAllTest() {
        stations.put("station1", Arrays.asList("state1", "state2", "state3"));
        stations.put("station2", Arrays.asList("state1"));
        stations.put("station3", Arrays.asList("state2"));
        Greedy greedy = new Greedy(stations);

        List<String> selectedStations = greedy.findStationsForFullCoverage();
        Set<String> coveredStates = coverageOfStations(selectedStations, stations);
        Set<String> allStates = unionOfAllStates(stations);

        assertEquals(allStates, coveredStates);
    }

    private Set<String> coverageOfStations(List<String> stationsList, Map<String, List<String>> stations) {
        Set<String> coverage = new HashSet<>();
        for (String station : stationsList) {
            coverage.addAll(stations.get(station));
        }
        return coverage;
    }

    private Set<String> unionOfAllStates(Map<String, List<String>> stations) {
        Set<String> allStates = new HashSet<>();
        for (List<String> states : stations.values()) {
            allStates.addAll(states);
        }
        return allStates;
    }
}
