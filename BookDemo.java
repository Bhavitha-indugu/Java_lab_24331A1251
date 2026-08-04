/*3.      Create a class Author with the following information.

Member variables : name (String), email (String), and gender (char) Parameterized Constructor: To initialize the variables.

Create a class Book with the following information. Member variables : name (String), author (of the class Author you have just created), price (double), and qtyInStock (int)

[Assumption: Each book will be written by exactly one Author]

Parameterized Constructor: To initialize the variables Getters and Setters for all the member variables

 In the main method, create a book object and print all details of the book (including the author details)*/
class Author {
    String name;
    String email;
    char gender;
    Author(String name,String email,char gender){
        this.name=name;
        this.email=email;
        this.gender=gender;
    }


    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public char getGender() {
        return gender;
    }}
    class Book {
    
    private String name;
    private Author author;
    private double price;
    private int qtyInStock;

    Book(String name, Author author, double price, int qtyInStock) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.qtyInStock = qtyInStock;
    }

    public String getName() {
        return name;
    }

    public Author getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public int getQtyInStock() {
        return qtyInStock;
    }
}


public class BookDemo {
    public static void main(String[] args) {

        Author a = new Author("Bhavi", "Bhavi@gmail.com", 'F');

        Book b = new Book("Java Programming", a, 550.0, 20);

        System.out.println("Book Name : " + b.getName());
        System.out.println("Price : " + b.getPrice());
        System.out.println("Stock : " + b.getQtyInStock());

        System.out.println("Author Name : " + b.getAuthor().getName());
        System.out.println("Author Email : " + b.getAuthor().getEmail());
        System.out.println("Author Gender : " + b.getAuthor().getGender());
    }
}
    

    

