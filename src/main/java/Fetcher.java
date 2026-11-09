import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

public class Fetcher {
    //CONSTANTS
    private static final int CLIENT_TIMEOUT = 5;
    private static final int DOWNLOAD_TIMEOUT = 60;    

    //this is the specific path to the internships listings
    private static final String LISTINGS_URL = "https://raw.githubusercontent.com/SimplifyJobs/Summer2027-Internships/dev/.github/scripts/listings.json";

    //HttpClient - only should be created once
    private final HttpClient client;

    public Fetcher() {
        //creates the client with a timeout of 5 seconds
        //in the constructor as it only needs to be created onces
        client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(CLIENT_TIMEOUT))
            .followRedirects(HttpClient.Redirect.NORMAL) //follows server redirects
            .build();

    }

    //fetches internship json
    public String fetchListings() throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create(LISTINGS_URL)) //converts String to URI
            .timeout(Duration.ofSeconds(DOWNLOAD_TIMEOUT)) //60 second download timeout
            .GET()
            .build();

        //gets the response of the json
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        //only if the response is 200 (which is OK), will we use the response
        if (response.statusCode() != 200) {
            throw new IOException("Failed to fetch listings, ERROR CODE: " + response.statusCode());
        }

        return response.body();
    }
}
