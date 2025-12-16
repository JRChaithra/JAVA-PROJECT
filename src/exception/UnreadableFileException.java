package exception;

public class UnreadableFileException extends Exception {
    public UnreadableFileException(String path) {
        super("Cannot read file: " + path);
    }
}
