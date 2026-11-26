package collect;

public abstract class Item {
	
	private int id;
	private String title;
	private int year;
	private int rating;
	private String status;
	
	public Item(int id, String title, int year, int rating, String status) {
		this.id = id;
		this.title = title;
		this.year = year;
		this.rating = rating;
		this.status = status;
	}
	
	public int getId() { return id; }
	public String getTitle() { return title; }
	public int getYear() { return year; }
	public int getRating() { return rating; }
	public String getStatus() { return status; }
	
	public void setTitle(String title) { this.title = title; }
	public void setYear(int year) { this.year = year; }
	public void setRating(int rating) { this.rating = rating; }
	public void setStatus(String status) { this.status = status; }
	
	public abstract String getType();
	public abstract String getExtraLabel();
	public abstract String getExtra();
	public abstract void setExtra(String extra);
	
    @Override
    public String toString() {
        String ratingText;
        if (rating == 0) {
            ratingText = "unrated";
        } else {
            ratingText = rating + "/10";
        }
        return "#" + id + " " + getType() + " | " + title + " (" + year + ") | "
                + ratingText + " | " + status + " | " + getExtraLabel() + ": " + getExtra();
    }
    public String toFileLine() {
    	return title + "|" + year + "|" + rating + "|" + status + "|" + getExtra();
    }
}