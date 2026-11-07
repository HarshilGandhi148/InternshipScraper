import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    void main() {
        //create new fetcher
        Fetcher fetcher = new Fetcher();

        try {
            String json = fetcher.fetchListings();

            //check the length + head of the string received
            System.out.println("Length: " + json.length());
            System.out.println(json.substring(0, 500));

            //publish to data folder
            Path outFile = Path.of("data", "listings.json");
            Files.writeString(outFile, json);

            /*
            From this test, I got these categories per internship. This can be used to build Listings class: 
                source, category, company_name, id, title, active, terms, date_updated, 
                date_posted, url, locations, company_url, is_visible, sponsorship, degrees
            */

        } catch (Exception e) {
            System.err.println(e.getMessage()); //since i had a custom error message
            System.exit(1);
        }
    }
}
