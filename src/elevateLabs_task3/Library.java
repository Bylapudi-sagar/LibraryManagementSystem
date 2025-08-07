package elevateLabs_task3;

import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    
    public Library() {
    	books = new ArrayList<Book>();
    }
    
    public void addBook(Book book) {
    	if(book != null) {
    		books.add(book);
    	}
    }
    
    public void issueBook(int bookId, User user) {
    	try {
    		if (user == null ) throw new NullPointerException("User not found.");
    		for(Book book : books) {
    			if(book.getId() == bookId && !book.isIssued()) {
    				book.issueBook();
    				user.issueBook(book);
    				System.out.println("Book issued to " + user.getName());
    				return;
    			}
    		}
    		System.out.println("Book is not available or already issued.");
    	}catch(Exception e) {
    		System.out.println("Error during book issue: " + e.getMessage());
    	}
    }
    
    public void returnBook(int bookId, User user) {
    	try {
    		if(user == null) throw new NullPointerException("User not found.");
    		for(Book book : user.getIssuedBooks()) {
    			if(book.getId() == bookId) {
    				book.returnBook();
    				user.returnBook(book);
    				System.out.println("Book returned: " + book.getTitle() );
    				return;
    			}
    		}
    		System.out.println("Book not found with user.");
    	}catch(Exception e) {
    		System.out.println("Error during book return: " + e.getMessage());
    	}
    }
}
