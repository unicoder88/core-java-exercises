package com.rkabanov.corejava.collections;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Set;

public class E3SetsTest {
    @Test
    public void testUnion() {
        var solution = new E3Sets();
        Set<String> result = solution.solveUnion(
                Set.of("Robert", "Nataly", "Mikky"),
                Set.of("Mikky", "Minni", "Macro")
        );

        assertEquals(
                Set.of("Robert", "Nataly", "Mikky", "Minni", "Macro"),
                result
        );
    }

    @Test
    public void testIntersection() {
        var solution = new E3Sets();
        Set<String> result = solution.solveIntersection(
                Set.of("Robert", "Nataly", "Mikky"),
                Set.of("Mikky", "Minni", "Macro")
        );

        assertEquals(
                Set.of("Mikky"),
                result
        );
    }

    @Test
    public void testDifference() {
        var solution = new E3Sets();
        Set<String> result = solution.solveDifference(
                Set.of("Robert", "Nataly", "Mikky"),
                Set.of("Mikky", "Minni", "Macro")
        );

        assertEquals(
                Set.of("Robert", "Nataly"),
                result
        );
    }
}
