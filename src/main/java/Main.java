import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;

public class Main {
    void main() {
        //create new fetcher
        Fetcher fetcher = new Fetcher();

        try {
            //get ntfy topic from the env variable (for security)
            String topic = System.getenv("NTFY_TOPIC");
            if (topic == null || topic.isBlank()) {
                throw new IllegalStateException("No NTFY_TOPIC set");
            }
            Notifier notifier = new Notifier(topic);

            //load all filters
            Filters filters = new Filters();
            filters.load(Path.of("data", "filters.txt"));

            //load seen internships
            SeenListings seen = new SeenListings(Path.of("data", "seen.txt"));
            seen.load();
            System.out.println("First run: " + seen.isFirstRun() + " | Seen: " + seen.size());

            String json = fetcher.fetchListings();

            //publish to data folder (for reference)
            Path outFile = Path.of("data", "listings.json");
            Files.writeString(outFile, json);

            /*
            I got these categories per internship. This can be used to build the Listing class: 
                source, category, company_name, id, title, active, terms, date_updated, 
                date_posted, url, locations, company_url, is_visible, sponsorship, degrees
            */

            //parse the listings into a list using GSON, then apply all filters (active, term, degree, keywords)
            List<Listing> filteredListings = filters.apply(parseListings(json));
            
            List<Listing> unseen = new ArrayList<>();
            for (Listing l : filteredListings) {
                if (!seen.contains(l.getId())) {
                    unseen.add(l);
                }
            }
            System.out.println("New matches: " + unseen.size());

            //send notifications
            if (seen.isFirstRun()) {
                notifier.sendBaseline(unseen.size()); //first run
            } else if (unseen.size() > Notifier.getSummaryLimit()) {
                notifier.sendSummary(unseen); //send summary noti
            } else {
                for (Listing l : unseen) {
                    notifier.sendListing(l); //one noti each
                }
            }

            //mark all new internships as seen
            for (Listing l : unseen) {
                seen.add(l.getId());
            }

            if (!unseen.isEmpty() || seen.isFirstRun()) {
                seen.save();
            }

        } catch (Exception e) {
            System.err.println("Error: " + e);
            System.exit(1);
        }
    }

    //uses GSON to parse the JSON file into Listing objects
    public static List<Listing> parseListings(String json) {
        Gson gson = new Gson();
        Type listType = new TypeToken<List<Listing>>() {}.getType();
        List<Listing> listings = gson.fromJson(json, listType);

        return listings;
    }
}
