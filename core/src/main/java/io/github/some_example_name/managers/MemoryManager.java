package io.github.some_example_name.managers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.utils.Json;

import java.util.ArrayList;

public class MemoryManager {

    private static final Preferences preferences = Gdx.app.getPreferences("User saves");

    public static void saveSoundSettings(boolean isOn) {
        preferences.putBoolean("isSoundOn", isOn);
        preferences.flush();
    }

    public static boolean loadIsSoundOn() {
        return preferences.getBoolean("isSoundOn", true);
    }

    public static void saveMusicSettings(boolean isOn) {
        preferences.putBoolean("isMusicOn", isOn);
        preferences.flush();
    }

    public static boolean loadIsMusicOn() {
        return preferences.getBoolean("isMusicOn", true);
    }

    public static void saveTableOfRecords(ArrayList<Integer> table) {

        Json json = new Json();
        String tableInString = json.toJson(table);
        preferences.putString("recordTable", tableInString);
        preferences.flush();
    }

    public static ArrayList<Integer> loadRecordsTable() {
        if (!preferences.contains("recordTable"))
            return null;

        String scores = preferences.getString("recordTable");
        Json json = new Json();
        ArrayList<Integer> table = json.fromJson(ArrayList.class, scores);
        return table;
    }

    public static void changeDifficulty() {
        String st = preferences.getString("difficultyLevel", "normal");
        if (st.equals("normal")) {
            st = "hard";
        } else if (st.equals("easy")) {
            st = "normal";
        } else {
            st = "easy";
        }
        preferences.putString("difficultyLevel", st);
        preferences.flush();
    }

    public static String loadDifficulty() {
        return preferences.getString("difficultyLevel", "easy");
    }

    public static float loadDifficultyNums() {
        String st = preferences.getString("difficultyLevel", "easy");
        if (st == "easy") {
            return 1f;
        } else if (st == "normal") {
            return 2.5f;
        }
        return 3f;
    }

}
