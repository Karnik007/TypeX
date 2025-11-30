package models;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Result {
    private String username,difficulty;
    private int wpm,accuracy;
    private long timeTaken;
    private Date date;
    public Result(String username, String difficulty, int wpm, int accuracy, long timeTaken) {
        this.username = username;
        this.difficulty = difficulty;
        this.wpm = wpm;
        this.accuracy = accuracy;
        this.timeTaken = timeTaken;
        this.date = new Date();
    }
    // Constructor for loading from file
    public Result(String username, String difficulty, int wpm, int accuracy, long timeTaken, Date date) {
        this(username, difficulty, wpm, accuracy, timeTaken);
        this.date = date;
    } 
    // Extended constructor with detailed stats
    public Result(String username, String difficulty, int wpm, int accuracy, 
                  long timeTaken, int totalWords, int correctChars, int totalChars) {
        this(username, difficulty, wpm, accuracy, timeTaken);

    } 
    public String toFileString() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        //store in the below format in the file
        return String.format("%s|%s|%d|%d|%d|%s",username, difficulty, wpm, accuracy, timeTaken, sdf.format(date));
    } 
    public static Result fromFileString(String line) {
        try {
            String[] parts = line.split("\\|");
            if (parts.length >= 6) {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Result result = new Result(
                    //get separate field and give it to user individually which is separated by "|"
                    parts[0], // username from file
                    parts[1], // difficulty
                    Integer.parseInt(parts[2]), // wpm
                    Integer.parseInt(parts[3]), // accuracy
                    Long.parseLong(parts[4]), // timeTaken
                    sdf.parse(parts[5]) // date
                );
            return result;
            }
        } catch (Exception e) {
            System.err.println("Error parsing result: " + e.getMessage());
        }
        return null;
    }  
    public String getUsername() { 
        return username; }
    public String getDifficulty() { 
        return difficulty; }
    public int getWpm() { 
        return wpm; }
    public int getAccuracy() { 
        return accuracy; }
    public long getTimeTaken() { 
        return timeTaken; }
    public Date getDate() { 
        return date; } 
    public String getFormattedDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy HH:mm");
        return sdf.format(date);
    }
}