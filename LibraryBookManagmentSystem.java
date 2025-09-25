package com.task3;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryBookManagmentSystem {
	public static void main(String[] args) {
		Library library = new Library();
		Scanner sc = new Scanner(System.in);
		library.addUser(new User(222, "Anand"));
		library.addUser(new User(333, "Happy"));
		library.addBook(new Book(1, "Money", "Jim"));
		library.addBook(new Book(2, "Life", "Siv"));

		while (true) {
			System.out.println("// Welcome to Library Details.//");
			System.out.println("Enter 1 to Show All Books");
			System.out.println("Enter 2 to Show All Users ");
			System.out.println("Enter 3 to Issue a Book");
			System.out.println("Enter 4 to Return a Book");
			System.out.println("Enter 5 to Exit from Library..");

			System.out.println("Enter Your Choice::");
			int choice = sc.nextInt();

			switch (choice) {
			case 1: {
				library.showBooks();
				break;
			}
			case 2: {
				library.showUsers();
				break;
			}
			case 3: {
				System.out.println("Enter Your UserId::");
				int userid = sc.nextInt();
				System.out.println("Enter Your BookId::");
				int bookid = sc.nextInt();

				library.issuebook(userid, bookid);
				break;
			}
			case 4: {
				System.out.println("Enter Your UserId::");
				int userid = sc.nextInt();
				System.out.println("Enter Your BookId::");
				int bookid = sc.nextInt();

				library.returnbook(userid, bookid);
				break;
			}
			case 5: {
				System.out.println("Exiting From The Library...Thank You..");
				break;
			}
			default: {
				System.out.println("Something Went Wrong..Pls Check Once..");
				sc.close();
			}
			
			}
		}

	}

}

class Book {
	private int bookid;
	private String bookname;
	private String bookauthor;
	private boolean isIssued;

	Book(int id, String name, String author) {
		this.bookid = id;
		this.bookname = name;
		this.bookauthor = author;
		this.isIssued = false;

	}

	public int getbookId() {
		return bookid;
	}

	public String getbookName() {
		return bookname;
	}

	public String getbookAuthor() {
		return bookauthor;
	}

	public boolean getisIssued() {
		return isIssued;
	}

	public void issuebook() {
		this.isIssued = true;
	}

	public void returnbook() {
		this.isIssued = false;
	}

	@Override
	public String toString() {
		return "Book [bookid=" + bookid + ", bookname=" + bookname + ", bookauthor=" + bookauthor + ", isIssued="
				+ isIssued + "]";
	}

}

class User {

	private List<Book> booksIssued = new ArrayList();
	private int userid;
	private String username;

	User(int id, String name) {
		this.userid = id;
		this.username = name;
	}

	public int getuserId() {
		return userid;
	}

	public String getusername() {
		return username;
	}

	public void issueBook(Book b) {
		booksIssued.add(b);
		b.issuebook();
	}

	public void returnBook(Book b) {
		booksIssued.remove(b);
		b.returnbook();
	}

	@Override
	public String toString() {
		return "User [booksIssued=" + booksIssued + ", userid=" + userid + ", username=" + username + "]";
	}

}

class Library {

	private List<Book> books = new ArrayList();
	private List<User> users = new ArrayList();

	public void addUser(User u) {
		users.add(u);
	}

	public void addBook(Book b) {
		books.add(b);
	}

	public void showUsers() {
		for (User allusers : users) {
			System.out.println(allusers);
		}
	}

	public void showBooks() {
		for (Book allbooks : books) {
			System.out.println(allbooks);
		}
	}

	public Book findBook(int bookid) {
		for (Book b : books) {
			if (b.getbookId() == bookid) {
				return b;
			}
		}
		return null;
	}

	public User findUser(int userid) {
		for (User u : users) {
			if (u.getuserId() == userid) {
				return u;
			}
		}
		return null;
	}

	public void issuebook(int userid, int bookid) {
		User user = findUser(userid);
		Book book = findBook(bookid);
		if (user != null && book != null && !book.getisIssued()) {
			user.issueBook(book);
			System.out.println("Book Issued Successfully..");
		} else {
			System.out.println("Book Can't Isuued..");
		}
	}

	public void returnbook(int userid, int bookid) {
		User user = findUser(userid);
		Book book = findBook(bookid);
		if (user != null && book != null && book.getisIssued()) {
			user.returnBook(book);
			System.out.println("Book Returned Successfully..");
		} else {
			System.out.println("Book Can't be Returned..");
		}
	}

}
