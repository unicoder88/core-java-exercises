package com.rkabanov.corejava.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/**
 * In an array list of strings, make each string uppercase
 */
public class E2ListOfStrings {
    public void solutionIterator(ArrayList<String> strings) {
        Iterator<String> iterator = strings.iterator();

        int index = 0;
        while (iterator.hasNext()) {
            String item = iterator.next();
            strings.set(index, item.toUpperCase());
            index++;
        }
    }

    public void solutionListIterator(ArrayList<String> strings) {
        ListIterator<String> iterator = strings.listIterator();

        while (iterator.hasNext()) {
            String item = iterator.next();
            iterator.set(item.toUpperCase());
        }
    }

    public void solutionLoopIndexValues(ArrayList<String> strings) {
        for (int i = 0; i < strings.size(); i++) {
            strings.set(i, strings.get(i).toUpperCase());
        }
    }

    public void solutionReplaceAll(ArrayList<String> strings) {
        strings.replaceAll(String::toUpperCase);
    }
}
