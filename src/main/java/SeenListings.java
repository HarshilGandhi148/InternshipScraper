import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SeenListings {
    private final Path file;
    private final Set<String> ids = new HashSet<>(); //use a hash set for quick lookup
    private boolean firstRun = false;

    public SeenListings(Path file) {
        this.file = file;
    }

    //reads seen.txt into the set, if the file doesn't exist, this is the first run and we load all internships
    public void load() throws IOException {
        if (!Files.exists(file)) {
            firstRun = true;
            return;
        }
        List<String> lines = Files.readAllLines(file);
        for (String line : lines) {
            String id = line.trim();
            if (!id.isEmpty()) {
                ids.add(id);
            }
        }
    }

    //checks if we've already seen this one
    public boolean contains(String id) {
        return ids.contains(id);
    }

    //marks a listing as seen (in hashset only, until save() is called)
    public void add(String id) {
        ids.add(id);
    }

    //writes every seen ID back to seen.txt, one per line
    public void save() throws IOException {
        Files.write(file, ids);
    }

    public boolean isFirstRun() {
        return firstRun;
    }

    public int size() {
        return ids.size();
    }
}
