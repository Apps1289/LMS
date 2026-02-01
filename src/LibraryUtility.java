import java.util.ArrayList;

public class LibraryUtility {


    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }


    public static void displaySystemMessage() {
        System.out.println("Welcome to Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        ArrayList<LibraryBook> books = new ArrayList<>();

        LibraryBook book1 = new LibraryBook("Java Programming", 101, "James Gosling");
        LibraryBook book2 = new LibraryBook("Python Basics", 102, "Guido", "Beginner friendly book");

        ReferenceBook refBook =
                new ReferenceBook("Encyclopedia", 201, "Britannica");

        books.add(book1);
        books.add(book2);
        books.add(refBook);


        book1.issueBook("Abhi");
        book2.issueBook("Rahul", 10);



        refBook.issueBook("Student");


        book1.returnBook();


        book1.displayBookDetails();

        System.out.println("Total Books: " + countTotalBooks(books));
    }
}

