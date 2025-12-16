package service;

import metric.CosineMetric;
import metric.SimilarityMetric;
import model.Document;
import model.TextDocument;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PlagiarismService {

    private List<Document> docs = new ArrayList<>();
    private SimilarityMetric metric = new CosineMetric();

    public void addDirectory(String dirPath) throws IOException {
        Path dir = Paths.get(dirPath);

        docs = Files.walk(dir)
                .filter(p -> p.toString().endsWith(".txt"))
                .map(p -> {
                    try {
                        return new TextDocument(p);
                    } catch (Exception e) {
                        System.out.println("Skipping file: " + p + " (" + e.getMessage() + ")");
                        return null;
                    }
                })
                .filter(d -> d != null)
                .collect(Collectors.toList());

        System.out.println("Loaded " + docs.size() + " documents.");
    }

    public void computeSimilarity() {
        int n = docs.size();
        if (n == 0) {
            System.out.println("No documents loaded. Use Add Directory first.");
            return;
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                double sim = metric.compute(docs.get(i), docs.get(j));

                System.out.println("Similarity between File" + i + " and File" + j +
                        " = " + String.format("%.2f%%", sim * 100));

                if (sim > 0.8) {
                    flagPlagiarism(i, j, sim);
                }
            }
        }
    }

    // CSV export method
    public void exportReport() throws IOException {
        int n = docs.size();
        if (n == 0) {
            System.out.println("No documents loaded. Use Add Directory first.");
            return;
        }

        StringBuilder csv = new StringBuilder("File,");
        for (int i = 0; i < n; i++) {
            csv.append("File").append(i).append(",");
        }
        csv.append("\n");

        for (int i = 0; i < n; i++) {
            csv.append("File").append(i).append(",");
            for (int j = 0; j < n; j++) {
                double sim = (i == j) ? 1.0 : metric.compute(docs.get(i), docs.get(j));
                csv.append(String.format("%.3f,", sim));
            }
            csv.append("\n");
        }

        Files.writeString(Paths.get("similarity_matrix.csv"), csv.toString());
        System.out.println("Exported similarity_matrix.csv");
    }

    private void flagPlagiarism(int i, int j, double sim) {
        String line = "Plagiarism suspected: File" + i + " vs File" + j +
                " = " + String.format("%.2f%%", sim * 100) + System.lineSeparator();

        System.out.print(line);

        try {
            Files.writeString(
                    Paths.get("plagiarism_flags.txt"),
                    line,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.out.println("Could not write to plagiarism_flags.txt: " + e.getMessage());
        }
    }
}
