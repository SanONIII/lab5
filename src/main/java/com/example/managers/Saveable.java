package com.example.managers;

import com.example.data.Movie;
import java.io.IOException;
import java.util.LinkedList;

public interface Saveable {
    void saveCollection(LinkedList<Movie> collection) throws IOException;
    LinkedList<Movie> load();
}
