package model;

import java.util.Map;

public abstract class Document {
    protected String content;

    public abstract Map<String, Integer> getFrequencyMap();

    public String getContent() {
        return content;
    }
}
