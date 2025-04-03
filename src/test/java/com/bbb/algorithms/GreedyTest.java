package com.bbb.algorithms;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
        Set<String> coveredStates = new HashSet<>();
        for (String station : selectedStations) {
            coveredStates.addAll(stations.get(station));
        }
        Set<String> allStates = new HashSet<>();
        for (List<String> states : stations.values()) {
            allStates.addAll(states);
        }

        assertEquals(allStates, coveredStates);
    }

    @Test
    void singleStationCoversAllTest() {
        stations.put("station1", Arrays.asList("state1", "state2", "state3"));
        stations.put("station2", Arrays.asList("state1"));
        stations.put("station3", Arrays.asList("state2"));
        Greedy greedy = new Greedy(stations);

        List<String> selectedStations = greedy.findStationsForFullCoverage();
        Set<String> coveredStates = new HashSet<>();
        for (String station : selectedStations) {
            coveredStates.addAll(stations.get(station));
        }
        Set<String> allStates = new HashSet<>();
        for (List<String> states : stations.values()) {
            allStates.addAll(states);
        }

        assertEquals(allStates, coveredStates);
    }

}
