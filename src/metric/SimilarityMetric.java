package metric;

import model.Document;

public interface SimilarityMetric {
    double compute(Document a, Document b);
}
