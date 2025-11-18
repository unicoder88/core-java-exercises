package com.rkabanov.corejava.collections;

import java.util.BitSet;
import java.util.HashSet;

public class E1SieveOfErathostenes {
    public HashSet<Integer> solutionHashSet(int n) {
        // add all numbers from 2 to n to a set
        var set = new HashSet<Integer>(n - 1, 1L);

        for (int i = 2; i < n; i++) {
            set.add(i);
        }

        // repeatedly find the smallest element s in the set
        for (int s = 2; s * s < n; s++) { // 2, 3, 4, ...
            if (!set.contains(s)) {
                continue;
            }

            // and remove s2, s * (s + 1), s * (s + 2), and so on
            // - take 2, remove 2, 4, 6, ... until n
            for (int multiply = 2; s * multiply < n; multiply++) {
                set.remove(s * multiply);
            }
        }

        return set;
    }

    public BitSet solutionBitSet(int n) {
        var set = new BitSet(n);

        // add all numbers from 2 to n to a set
        set.set(2 - 1, n - 1); // true from 2 until N-th position, 0-based

        // repeatedly find the smallest element s in the set
        for (int s = 2; s * s < n; s++) { // 2, 3, 4, ...
            if (!set.get(s - 1)) {
                // false - already excluded
                continue;
            }

            // and remove s2, s * (s + 1), s * (s + 2), and so on
            // - take 2, remove 2, 4, 6, ... until n
            for (int multiply = 2; s * multiply < n; multiply++) {
                set.set(s * multiply - 1, false);
            }
        }

        return set;
    }
}
