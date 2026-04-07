package org.example.repository;

import java.util.List;
import java.util.Map;

public interface DataStorage<K, V> {
    Map<K, V> readData(String path);

    void writeData(String path, List<V> dataList);
}
