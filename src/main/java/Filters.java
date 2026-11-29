import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Filters {
    private String term;
    private List<String> degrees = new ArrayList<>();
    private List<String> keywords = new ArrayList<>();

    //reads filters.txt and loads it into the Filters object holding its values
    public  void load(Path file) throws IOException {
        Path filtersPath = file;
        boolean inKeywords = false;


        List<String> lines = Files.readAllLines(filtersPath);

        //loops through each line in filters.txt
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            line = line.trim().toLowerCase();

            if (line.startsWith("#") || line.isEmpty()) {
                continue;
            }

            if (inKeywords) {
                keywords.add(line);
                continue;
            }

            if (line.startsWith("keywords:")) {
                inKeywords = true;
                continue;
            }

            String[] split = line.split(":", 2); //only 2 sides, any other : shouldn't trigger a split
            String key = split[0].trim();
            String value = split[1].trim();

            if (key.equals("term")) {
                term = value;
            } else if (key.equals("degree")) {
                for (String degree : value.split(",")) {
                    String trimmed = degree.trim();
                    if (!trimmed.isEmpty()) {
                        degrees.add(trimmed);
                    }
                }
            } else {
                throw new IOException("Unknown filter: " + key);
            }
        }

    }

    public String getTerm() {
        return term;
    }

    public List<String> getDegrees() {
        return degrees;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    //applies the 4 filters per listing
    public List<Listing> apply(List<Listing> listings) {
        List<Listing> result = filterActive(listings);
        result = filterByTerm(result);
        result = filterByDegree(result);
        result = filterByKeywords(result);
        return result;
    }

    //keeps only listings that are currently open and shown on Simplify
    private List<Listing> filterActive(List<Listing> listings) {
        List<Listing> results = new ArrayList<>();

        for (Listing l : listings) {
            if (l.isActive() && l.isVisible()) {
                results.add(l);
            }
        }

        return results;
    }

    //filter by term
    private List<Listing> filterByTerm(List<Listing> listings) {
        List<Listing> results = new ArrayList<>();

        for (Listing l : listings) {
            if (l.getTerms() == null) {
                continue;
            }

            for (String t : l.getTerms()) {
                if (t.toLowerCase().equals(term)) {
                    results.add(l);
                    break;
                }
            }
        }

        return results;
    }

    //keeps listings that accept a least one of our degrees
    private List<Listing> filterByDegree(List<Listing> listings) {
        List<Listing> results = new ArrayList<>();

        for (Listing l : listings) {
            //no degrees means keep it
            if (l.getDegrees() == null || l.getDegrees().isEmpty()) {
                results.add(l);
                continue;
            }

            for (String d : l.getDegrees()) {
                if (degrees.contains(d.toLowerCase())) {
                    results.add(l);
                    break;
                }
            }
        }

        return results;
    }

    //only filter the title for keyword - part of MVP scope
    private List<Listing> filterByKeywords(List<Listing> listings) {
        List<Listing> results = new ArrayList<>();

        for (Listing l : listings) {
            if (l.getTitle() == null) {
                continue;
            }

            String title = l.getTitle().toLowerCase();

            for (String keyword : keywords) {
                if (title.contains(keyword)) {
                    results.add(l);
                    break;
                }
            }
        }

        return results;
    }
}
