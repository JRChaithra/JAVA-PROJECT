package metric;

import model.Document;

import java.util.Map;

public class CosineMetric implements SimilarityMetric {

    @Override
    public double compute(Document a, Document b) {
        Map<String, Integer> fa = a.getFrequencyMap();
        Map<String, Integer> fb = b.getFrequencyMap();

        double dot = 0;
        double normA = 0;
        double normB = 0;

        for (Map.Entry<String, Integer> ea : fa.entrySet()) {
            int va = ea.getValue();
            normA += va * va;

            int vb = fb.getOrDefault(ea.getKey(), 0);
            dot += va * vb;
        }

        for (int vb : fb.values()) {
            normB += vb * vb;
        }

        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }
}
