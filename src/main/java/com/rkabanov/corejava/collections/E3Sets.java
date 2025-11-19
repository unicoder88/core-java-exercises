package com.rkabanov.corejava.collections;

import java.util.HashSet;
import java.util.Set;

public class E3Sets {
    public <T> Set<T> solveUnion(Set<T> a, Set<T> b) {
        HashSet<T> result = new HashSet<>(a);
        result.addAll(b);

        return result;
    }

    public <T> Set<T> solveIntersection(Set<T> a, Set<T> b) {
        HashSet<T> result = new HashSet<>(a);

        result.retainAll(b);

        return result;
    }

    public <T> Set<T> solveDifference(Set<T> a, Set<T> b) {
        HashSet<T> result = new HashSet<>(a);

        result.removeAll(b);

        return result;
    }
}
