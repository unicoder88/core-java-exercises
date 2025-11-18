package com.rkabanov.corejava.collections;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Set;

public class E1SieveOfErathostenesTest {
    @Test
    public void testHashSet() {
        var solution = new E1SieveOfErathostenes();
        Set<Integer> result = solution.solutionHashSet(30);

        System.out.println("Hash values - " + result.toString());

        assertArrayEquals(new Integer[]{2, 3, 5, 7, 11, 13, 17, 19, 23, 29}, result.toArray(new Integer[0]));
    }

    @Test
    public void testBitSet() {
        var solution = new E1SieveOfErathostenes();
        final int n = 30;
        BitSet result = solution.solutionBitSet(n);

        // extract positions of true bits
        var positions = new ArrayList<Integer>(n);
        for (int i = 2 - 1; i < n - 1; i++) {
            if (result.get(i)) {
                positions.add(i + 1); // convert to human 1-based
            }
        }

        System.out.println("Bits positions - " + positions.toString());

        assertArrayEquals(new Integer[]{2, 3, 5, 7, 11, 13, 17, 19, 23, 29}, positions.toArray(new Integer[0]));
    }
}
