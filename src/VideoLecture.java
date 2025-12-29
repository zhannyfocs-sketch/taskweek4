public class VideoLecture extends ContentItem {
    private String quality;
    public VideoLecture(String title, int year, int durationMinutes, String quality) {
        super(title, year, durationMinutes);
        setQuality(quality);
    }
    public String getQuality() {
        return quality;
    }
    public void setQuality(String quality) {
        if(quality == null){
            throw new IllegalArgumentException("Quality cannot be null");
        }
        this.quality = quality;
    }
    @Override
    public double getLicenseCost(int currentYear) {
        int ageFactor = (getAge(currentYear) <=2) ? 5:2;
        return 0.05 * durationMinutes + ageFactor;
    }
    @Override
    public String toString() {
        return super.toString() + "\nQuality: " + getQuality();
    }
}
