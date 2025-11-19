package com.rkabanov.corejava.collections;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.ArrayList;
import java.util.List;

public class E2ListOfStringsTest {
    @Test
    public void testSolutionIterator() {
        var solution = new E2ListOfStrings();
        ArrayList<String> strings = new ArrayList<>(List.of("Robert", "Nataly", "Mikky", "Robert"));
        solution.solutionIterator(strings);
        assertArrayEquals(new String[]{"ROBERT", "NATALY", "MIKKY", "ROBERT"}, strings.toArray());
    }

    @Test
    public void testSolutionLostIterator() {
        var solution = new E2ListOfStrings();
        ArrayList<String> strings = new ArrayList<>(List.of("Robert", "Nataly", "Mikky", "Robert"));
        solution.solutionListIterator(strings);
        assertArrayEquals(new String[]{"ROBERT", "NATALY", "MIKKY", "ROBERT"}, strings.toArray());
    }

    @Test
    public void testSolutionLoopIndexValues() {
        var solution = new E2ListOfStrings();
        ArrayList<String> strings = new ArrayList<>(List.of("Robert", "Nataly", "Mikky", "Robert"));
        solution.solutionLoopIndexValues(strings);
        assertArrayEquals(new String[]{"ROBERT", "NATALY", "MIKKY", "ROBERT"}, strings.toArray());
    }

    @Test
    public void testSolutionReplaceAll() {
        var solution = new E2ListOfStrings();
        ArrayList<String> strings = new ArrayList<>(List.of("Robert", "Nataly", "Mikky", "Robert"));
        solution.solutionReplaceAll(strings);
        assertArrayEquals(new String[]{"ROBERT", "NATALY", "MIKKY", "ROBERT"}, strings.toArray());
    }
}
