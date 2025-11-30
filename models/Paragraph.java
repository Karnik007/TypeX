package models;

public class Paragraph {
    private String text;
    private String difficulty;
    private int wordCount;
    private double avgWordLength;

    public Paragraph(String text, String difficulty) {
        this.text = text;
        this.difficulty = difficulty;
        calculateMetrics();
    }

    private void calculateMetrics() {
        String[] words = text.split("\\s+");
        wordCount = words.length;
        avgWordLength = 0;
        for (String word : words)
        {
            avgWordLength =avgWordLength+ word.length();
        }
        if (wordCount > 0)
        {
            avgWordLength =avgWordLength/ wordCount;
        } 
    }

    public String getText() 
    { 
        return text; 
    }
    public String getDifficulty() 
    { 
        return difficulty; 
    }
    public int getWordCount() 
    { 
        return wordCount; 
    }
    public double getAvgWordLength() 
    { 
        return avgWordLength; 
    }
    public int getCharCount() 
    { 
        return text.length(); 
    }
}