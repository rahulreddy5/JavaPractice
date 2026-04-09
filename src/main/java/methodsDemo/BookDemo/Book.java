package methodsDemo.BookDemo;


public class Book {

	String title;
	String author;
	int ISBN;
	
	

	public Book(String title, String author, int iSBN) {
		
		this.title = title;
		this.author = author;
		ISBN = iSBN;
	
	}
	
	public void display() {
		System.out.println("title: " + title + " author: "+ author + " ISBN: "+ ISBN);
	}
	
	
	
}
