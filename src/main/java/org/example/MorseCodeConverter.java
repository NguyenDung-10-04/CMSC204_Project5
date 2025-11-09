package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MorseCodeConverter {
    public static MorseCodeTree tree = new MorseCodeTree();
    public static String convertToEnglish(String code) {
        if (code == null || code.trim().isEmpty()) return "";

        StringBuilder english = new StringBuilder();
        String[] words = code.trim().split("\\s*/\\s*");

        for (int i = 0; i < words.length; i++) {
            String[] letters = words[i].trim().split("\\s+");
            for (String morse : letters) {
                if (!morse.isEmpty()) {
                    String letter = tree.fetch(morse.trim());
                    if (letter != null && !letter.isEmpty()) {
                        english.append(letter.toLowerCase());
                    }
                }
            }
            if (i < words.length - 1) {
                english.append(" ");
            }
        }
        return english.toString().toLowerCase();
    }

    public static String convertToEnglish(File file) throws IOException {
        String code = Files.readString(file.toPath());
        return convertToEnglish(code);
    }

    public static String printTree() {
        ArrayList<String> list = tree.toArrayList();
        return String.join(" ", list);
    }
}