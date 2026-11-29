import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.google.gson.Gson;

public class Notifier {

    //CONSTANTS
    private static final String NTFY_URL = "https://ntfy.sh";
    private static final String SIMPLIFY_URL = "https://github.com/SimplifyJobs/Summer2027-Internships";
    private static final int SUMMARY_LIMIT = 10; //max listings shown in a summary noti
    private static final int CLIENT_TIMEOUT = 10;

    private final String topic;
    private final HttpClient client;
    private final Gson gson = new Gson();

    public Notifier(String topic) {
        this.topic = topic;
        
        //creates the client with a timeout of 10 seconds
        //in the constructor as it only needs to be created onces
        client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(CLIENT_TIMEOUT))
            .followRedirects(HttpClient.Redirect.NORMAL) //follows server redirects
            .build();
    }

    // one notification for one listing; tapping it opens the apply link
    public void sendListing(Listing l) throws Exception {
        //format of noti title (company: job name)
        String title = l.getCompanyName() + ": " + l.getTitle();

        //format of noti message (locations)
        String message;
        if (l.getLocations() == null || l.getLocations().isEmpty()) {
            message = "Location not listed";
        } else {
            message = String.join(" | ", l.getLocations());
        }

        //getURL sends the direct application link
        send(title, message, l.getUrl());
    }

    //one notification summarizing many listings
    public void sendSummary(List<Listing> listings) throws Exception {
        String title = listings.size() + " new internships";
        int shown = Math.min(listings.size(), SUMMARY_LIMIT); //only show max SUMMARY_LIMIT internships

        String message = "";
        for (int i = 0; i < shown; i++) {
            Listing l = listings.get(i);
            message += l.getCompanyName() + ": " + l.getTitle() + "\n";
        }
        
        if ((listings.size() - shown) > 0) {
            message += "...and " + (listings.size() - shown) + " more";
        }
        send(title, message, SIMPLIFY_URL);
    }

    //first-run notification
    public void sendBaseline(int count) throws Exception {
        send("Internship Scraper is running", "Now tracking " + count + " internships", SIMPLIFY_URL);
    }

    //builds the JSON body and POSTs it to ntfy
    private void send(String title, String message, String clickUrl) throws Exception {
        
        //use hashmap since JSOn has a key to value setup
        Map<String, Object> body = new HashMap<>();
        body.put("topic", topic);
        body.put("title", title);
        body.put("message", message);
        body.put("click", clickUrl);

        String json = gson.toJson(body);

        //create HTTP request similar to fetecher
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(NTFY_URL)) //converts String to URI
            .timeout(Duration.ofSeconds(10))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json)) //use POST for sending data
            .build();

        //gets the response of the json
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        //only if the response is 200 (which is OK), the message is sent
        if (response.statusCode() != 200) {
            throw new IOException("Notification failed, ERROR CODE: " + response.statusCode() + ", BODY: " + response.body());
        }
    }

    public static int getSummaryLimit()
    {
        return SUMMARY_LIMIT;
    }
}