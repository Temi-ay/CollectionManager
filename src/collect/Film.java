package collect;

public class Film extends Item {
	
	private String director;
	
	public Film(int id, String title, int year, int rating, String status, String director) {
		super(id, title, year, rating, status);
		this.director = director;
	}
	
	@Override
	public String getType() { return "Film"; }

	@Override
	public String getExtraLabel() { return "Director"; }
	
	@Override
	public String getExtra() { return director; }
	
	@Override
	public void setExtra( String extra) { this.director = extra; }
}
