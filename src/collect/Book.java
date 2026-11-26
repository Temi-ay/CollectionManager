package collect;

public class Book extends Item{
	private String author;
	
	public Book(int id, String title, int year, int rating, String status, String author) {
		super(id, title, year, rating, status);
		this.author = author;
	}
	
	@Override
	public String getType() { return "Book"; }
	
	@Override
	public String getExtraLabel() {return "Author"; }
	
	@Override
	public String getExtra() {return author; }
	
	@Override
	public void setExtra(String extra) {this.author = extra; }
}
