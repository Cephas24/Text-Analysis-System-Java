package com.analyzer;
import java.util.*;

public class BasiqueAnal implements TextAnalyse{
	 @Override
    public void analyze(String text){
    	String cleaned = text.toLowerCase().replaceAll("[^a-zA-Z0-9\\s]", " ");
    	String[] sentences = text.split("[.!?]");
        	String[] mots = cleaned.split("\\s+");

        System.out.println("Le texte compte "+mots.length+" mots");
        System.out.println("Le texte compte "+sentences.length+" phrases");
    }
}