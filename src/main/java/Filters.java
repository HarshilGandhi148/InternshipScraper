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

        //loops through each line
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
}
