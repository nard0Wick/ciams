package com.ccyr.ciams.utils.Functions;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class CollectionProcessors {
    public static <T> Set<T> findDuplicates(Collection<T> objectCollection){
        Set<T> filteredSns = new HashSet<>();
        return objectCollection.stream()
            .filter(i -> !filteredSns.add(i))
            .collect(Collectors.toSet());
    }
}
