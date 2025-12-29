public abstract class ContentItem {
    protected int id;
    protected static int idGen = 1;
    protected String title;
    protected int year;
    protected int durationMinutes;

    public ContentItem(){
        this.id = idGen++;
    }
    public ContentItem(String title, int year, int durationMinutes) {
        this();
        setTitle(title);
        setYear(year);
        setDurationMinutes(durationMinutes);
    }
    public int getId(){
        return this.id;
    }

    public String getTitle() {
        return title;
    }
    public int getYear(int currentYear) {
        return currentYear - this.year;
    }
    public int getDurationMinutes() {
        return this.durationMinutes;
    }
    public void setTitle(String title) {
        if(title == null){
            throw new IllegalArgumentException("Title cannot be null");
        }
        this.title = title;
    }
    public void setYear(int year) {
        if(year < 1900 || year > 2025){
            throw new IllegalArgumentException("Year out of range");
        }
    }
    public void setDurationMinutes(int durationMinutes) {
        if(durationMinutes < 0) {
            throw new IllegalArgumentException("Duration cannot be negative");
        }
        this.durationMinutes = durationMinutes;

    }

    public int getAge(int currentYear) {
        return currentYear - year;
    }

    public abstract double getLicenseCost(int currentYear);

    @Override
    public String toString() {
        return id + " " + title + " " + year + " " + durationMinutes;
    }
}
