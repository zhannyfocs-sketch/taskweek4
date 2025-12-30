public class PodcastEpisode extends ContentItem{
    private String hostname;
    public PodcastEpisode(String title, int year, int durationMinutes, String hostname) {
        super(title, year, durationMinutes);
        setHostname(hostname);
    }
    public String getHostname() {
        return hostname;
    }
    public void setHostname(String hostname) {
        if(hostname == null){
            throw new IllegalArgumentException("Hostname cannot be null");
        }
        this.hostname = hostname;
    }
    @Override
    public double getLicenseCost(int currentYear) {
        int ageFactor = (getAge(currentYear) <=2) ? 3:1;
        return 0.03 * durationMinutes + ageFactor;
    }
    @Override
    public String toString() {
        return super.toString() + "\nPodcastEpisode: " + getHostname();
    }
}
