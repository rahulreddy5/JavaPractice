package methodsDemo.BookDemo;

import java.util.ArrayList;
import java.util.List;

public class ListOfBooks {
	private List<Book> books = new ArrayList<>();

	public void addBooks(Book book) {
		books.add(book);
		System.out.println("book added: " + book.title);
	}

	public void removeBooks(String title) {
	    for (int i = 0; i < books.size(); i++) {
	        if (books.get(i).title.equals(title)) {
	            books.remove(i);
	            break;
	        }
	    }
	}
	
	 public void displayBooks() {
	        for (Book book: books) {
	            book.display();
	        }
	    }
}
