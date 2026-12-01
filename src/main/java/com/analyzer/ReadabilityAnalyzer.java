package com.analyzer;
public class ReadabilityAnalyzer implements TextAnalyse{

    @Override
    public void analyze(String text) {

        String[] sentences = text.split("[.!?]");
        String cleaned = text.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
        String[] words = cleaned.split("\\s+");

        double avgWords= (double) words.length / sentences.length;

        System.out.println("=== READABILITY ===");

        if (avgWords< 15) {
            System.out.println("Easy readability");
        } else if (avgWords< 20) {
            System.out.println("Medium readability");
        } else {
            System.out.println("Hard readability");
        }
    }
}