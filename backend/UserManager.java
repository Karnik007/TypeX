package backend;

import models.Result;
import java.util.*;

public class UserManager {
    private static UserManager instance;
    private String currentUser;
    private Map<String, UserProfile> profiles;

    private UserManager() {
        this.profiles = new HashMap<>();
        loadProfiles();
    }

    public static UserManager getInstance() {
        if (instance == null) {
            instance = new UserManager();
        }
        return instance;
    }

    public boolean login(String username) {
        if (username == null || username.trim().isEmpty()) {
            return false;
        }
        currentUser = username.trim();
        if (!profiles.containsKey(currentUser)) {
            profiles.put(currentUser, new UserProfile(currentUser));
        }
        return true;
    }

    public String getCurrentUser() {//If there is no user then it will login as guest
        return currentUser != null ? currentUser : "Guest";
    }

    public UserProfile getCurrentProfile() {
        if (currentUser == null)
            return null;
        return profiles.get(currentUser);
    }

    private void loadProfiles() {
        List<Result> allResults = DataManager.loadAllResults();
        for (Result result : allResults) {
            String username = result.getUsername();
            if (!profiles.containsKey(username)) {
                profiles.put(username, new UserProfile(username));
            }
            profiles.get(username).addResult(result);
        }
    }

    public void updateProfile(Result newResult) {
        String username = newResult.getUsername();
        if (!profiles.containsKey(username)) {
            profiles.put(username, new UserProfile(username));
        }
        profiles.get(username).addResult(newResult);
    }

    public static class UserProfile {
        private String username;
        private List<Result> results;
        private int totalTests, bestWPM;
        private double avgWPM, avgAccuracy;
        private long totalTimeTyping;

        public UserProfile(String username) {
            this.username = username;
            this.results = new ArrayList<>();
            this.totalTests = 0;
            this.bestWPM = 0;
            this.avgWPM = 0;
            this.avgAccuracy = 0;
            this.totalTimeTyping = 0;
        }

        public void addResult(Result result) {
            results.add(result);
            updateStats();
        }

        private void updateStats(){//update stats of wpm and accuracy
            if (results.isEmpty())
                return;
            totalTests = results.size();
            int totalWPM = 0, totalAcc = 0;
            totalTimeTyping = 0;
            for (Result r : results) {
                totalWPM += r.getWpm();
                totalAcc += r.getAccuracy();
                totalTimeTyping += r.getTimeTaken();
                if (r.getWpm() > bestWPM) {
                    bestWPM = r.getWpm();
                }
            }
            avgWPM = totalWPM / (double) totalTests;
            avgAccuracy = totalAcc / (double) totalTests;
        }

        // Getters
        public String getUsername() {
            return username;
        }

        public List<Result> getResults() {
            return new ArrayList<>(results);
        }

        public int getTotalTests() {
            return totalTests;
        }

        public int getBestWPM() {
            return bestWPM;
        }

        public double getAvgWPM() {
            return avgWPM;
        }

        public double getAvgAccuracy() {
            return avgAccuracy;
        }

        public long getTotalTimeTyping() {
            return totalTimeTyping;
        }
    }
}