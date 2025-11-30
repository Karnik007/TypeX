package backend;

import models.Paragraph;

public class TypingEngine {

    private Paragraph currentParagraph;
    private StringBuilder userInput;
    private long startTime;
    private long endTime;
    private boolean isActive;
    private int correctChars;
    private int totalChars;

    public TypingEngine() {
        this.userInput = new StringBuilder();
        this.isActive = false;
    }

    // Start a new typing test
    public void startTest(Paragraph paragraph) {
        this.currentParagraph = paragraph;
        this.userInput = new StringBuilder();
        this.startTime = System.currentTimeMillis();
        this.endTime = 0;
        this.isActive = true;
        this.correctChars = 0;
        this.totalChars = 0;
    }

    // Update typed input continuously
    public void updateInput(String input) {
        if (!isActive) return;

        userInput = new StringBuilder(input);
        calculateStats();
    }

    // Compare typed text with original paragraph
    private void calculateStats() {
        correctChars = 0;
        totalChars = userInput.length();
        String original = currentParagraph.getText();

        for (int i = 0; i < Math.min(userInput.length(), original.length()); i++) {
            if (userInput.charAt(i) == original.charAt(i)) {
                correctChars++;
            }
        }
    }

    // End the typing test
    public void endTest() {
        if (!isActive) return;

        this.endTime = System.currentTimeMillis();
        this.isActive = false;
        calculateStats();
    }

    // Calculate current WPM
    public int getCurrentWPM() {
        if (!isActive && endTime == 0) return 0;

        long elapsedMs = isActive ?System.currentTimeMillis() - startTime :endTime - startTime;

        if (elapsedMs <= 0) return 0;

        double minutes = elapsedMs / 60000.0;
        double words = correctChars / 5.0; // Standard: 5 chars = 1 word

        return (int) (words / minutes);
    }

    // Calculate accuracy
    public int getAccuracy() {
        if (totalChars == 0) return 100;
        return (int) ((correctChars * 100.0) / totalChars);
    }

    // This is used to gat elapsed time in second.
    public long getElapsedSeconds() {
        if (!isActive && endTime == 0) return 0;

        long elapsedMs = isActive ?
                System.currentTimeMillis() - startTime :
                endTime - startTime;

        return elapsedMs / 1000;
    }

    // Check if typing is complete
    public boolean isComplete() {
        return userInput.length() >= currentParagraph.getText().length();
    }

    // Percentage progress of typing
    public double getProgress() {
        if (currentParagraph == null) return 0;
        return (userInput.length() * 100.0) / currentParagraph.getText().length();
    }
}