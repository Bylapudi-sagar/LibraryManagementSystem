package elevateLabs_task3;

public class Book {
    
	private int id;
	private String title;
	private String author;
	private boolean isIssued;
	
	public Book(int id, String title, String author) {
		super();
		if(id < 0) throw new IllegalArgumentException("Book ID cannot be negative");
		this.id = id;
		this.title = title;
		this.author = author;
		this.isIssued = false;
	}

	public int getId() {
		return id;
	}
	
	public String getTitle() {
		return title;
	}

	public String getAuthor() {
		return author;
	}
	public boolean isIssued() {
		return isIssued;
	}
  
	public void issueBook() { this.isIssued =true; }
	
	public void returnBook() {this.isIssued = false;}	
}
