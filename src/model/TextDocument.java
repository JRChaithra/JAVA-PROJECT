package model;

import exception.UnreadableFileException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class TextDocument extends Document {

    public TextDocument(Path path) throws UnreadableFileException {
        try {
            content = Files.readString(path).toLowerCase();
        } catch (IOException e) {
            throw new UnreadableFileException(path.toString());
        }
    }

    @Override
    public Map<String, Integer> getFrequencyMap() {
        Map<String, Integer> freq = new HashMap<>();
        Pattern wordPattern = Pattern.compile("\\w+");

        wordPattern.matcher(content).results().forEach(match -> {
            String word = match.group();
            freq.merge(word, 1, Integer::sum);
        });

        return freq;
    }
}
