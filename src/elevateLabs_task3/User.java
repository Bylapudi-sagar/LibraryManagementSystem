package elevateLabs_task3;

import java.util.ArrayList;

public class User {
  
	 private int id;
	 private String name;
	 private ArrayList<Book> issuedBooks;
	 
	 public User(int id,String name) {
		 if(name == null || name.isEmpty() ) {
			 throw new IllegalArgumentException("User name cannot be empty");
		 }
		 this.id = id;
		 this.name = name;
		 this.issuedBooks = new ArrayList<Book>();
	 }
	 
	 public void issueBook(Book book) {
		 if(book != null) {
			 issuedBooks.add(book);
		 }
	 }
	 
	 public void returnBook(Book book) {
		 if(book != null && issuedBooks.contains(book)) {
			 issuedBooks.remove(book);
		 }
	 }
	 
	 public ArrayList<Book> getIssuedBooks(){
		 return issuedBooks;
	 }
	 
	 public String getName() {
		 return name;
	 }
}
