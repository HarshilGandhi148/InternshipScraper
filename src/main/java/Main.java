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
            Filters filters = new Filters();
            filters.load(Path.of("data", "filters.txt"));
            System.out.println(filters.getTerm() + " | " + filters.getDegrees() + " | " + filters.getKeywords());

            String json = fetcher.fetchListings();

            //publish to data folder
            Path outFile = Path.of("data", "listings.json");
            Files.writeString(outFile, json);

            /*
            I got these categories per internship. This can be used to build the Listing class: 
                source, category, company_name, id, title, active, terms, date_updated, 
                date_posted, url, locations, company_url, is_visible, sponsorship, degrees
            */

            //parse the listings into a list using GSON, filter only active & visible listings
            List<Listing> activeListings = filterActive(parseListings(json));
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

    //keeps only listings that are currently open and shown on Simplify
    public static List<Listing> filterActive(List<Listing> listings) {
        List<Listing> activeListings = new ArrayList<>();

        for (Listing l : listings) {
            if (l.isActive() && l.isVisible()) {
                activeListings.add(l);
            }
        }

        return activeListings;
    }
}
