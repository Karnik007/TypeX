package backend;

import java.io.*;
import java.util.*;
import models.Result;

public class DataManager {
    // file names where we store the data
    private static final String RESULTS_FILE = "results.txt";
    private static final String USER_SETTINGS_FILE = "settings.txt";

    // saves a typing test result to the file
    // the 'true' in FileWriter means append mode, so we add new results at the end
    public static void saveResult(Result result) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(RESULTS_FILE, true))) {
            writer.println(result.toFileString());
        } catch (IOException e) {
            System.err.println("Error saving result: " + e.getMessage());
        }
    }

    // reads all results from the file and returns them as a list
    public static List<Result> loadAllResults() {
        List<Result> results = new ArrayList<>();
        File file = new File(RESULTS_FILE);

        // if file doesn't exist yet, just return empty list
        if (!file.exists()) {
            return results;
        }

        // try-with-resources automatically closes the file when done
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Result result = Result.fromFileString(line);
                if (result != null) {
                    results.add(result);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading results: " + e.getMessage());
        }

        return results;
    }

    public static List<Result> getResultsByUser(String username) {
        List<Result> allResults = loadAllResults();
        List<Result> userResults = new ArrayList<>();

        for (Result result : allResults) {
            if (result.getUsername().equalsIgnoreCase(username)) {
                userResults.add(result);
            }
        }

        return userResults;
    }

    // gets top N results sorted by WPM (highest first)
    public static List<Result> getTopResults(int limit) {
        List<Result> results = loadAllResults();
        // sort by WPM descending - b.getWpm() - a.getWpm() means highest first
        results.sort((a, b) -> Integer.compare(b.getWpm(), a.getWpm()));

        if (results.size() > limit) {
            return results.subList(0, limit);
        }
        return results;
    }

    // ============ User Settings Management ============

    public static void saveUserSetting(String key, String value) {
        Properties props = loadUserSettings();
        props.setProperty(key, value);

        try (FileOutputStream out = new FileOutputStream(USER_SETTINGS_FILE)) {
            props.store(out, "TypeX User Settings");
        } catch (IOException e) {
            System.err.println("Error saving settings: " + e.getMessage());
        }
    }

    public static Properties loadUserSettings() {
        Properties props = new Properties();
        File file = new File(USER_SETTINGS_FILE);

        if (file.exists()) {
            try (FileInputStream in = new FileInputStream(file)) {
                props.load(in);
            } catch (IOException e) {
                System.err.println("Error loading settings: " + e.getMessage());
            }
        }

        return props;
    }

    public static String getUserSetting(String key, String defaultValue) {
        Properties props = loadUserSettings();
        return props.getProperty(key, defaultValue);
    }
}