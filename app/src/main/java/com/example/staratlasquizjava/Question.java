package com.example.staratlasquizjava;

import java.util.List;

public class Question {
    public final String id;
    public final String title;
    public final String image;
    public final List<String> options;
    public final int correctIndex;

    public Question(String id, String title, String image, List<String> options, int correctIndex) {
        this.id = id;
        this.title = title;
        this.image = image;
        this.options = options;
        this.correctIndex = correctIndex;
    }
}
