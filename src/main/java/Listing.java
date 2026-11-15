import java.util.List;

public class Listing {

    //all relevant job fields
    private String id;
    private String company_name;
    private String title;
    private String url;
    private List<String> locations;
    private List<String> terms;
    private boolean active;
    private boolean is_visible;
    private long date_posted;
    private List<String> degrees;

    public String getId() {
        return id;
    }

    public String getCompanyName() {
        return company_name;
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public List<String> getLocations() {
        return locations;
    }

    public List<String> getTerms() {
        return terms;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isVisible() {
        return is_visible;
    }

    public long getDatePosted() {
        return date_posted;
    }

    public List<String> getDegrees() {
        return degrees;
    }
}
