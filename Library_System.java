import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
class Library_System{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library MLibrary = new Library();
     
       System.out.println("Welcome to the library");
       System.out.println("please enter the option that you want to perfom");
       boolean exit  = false;
       while(!exit){
        System.out.println("enter the no");
        System.out.println("enter 1 for display all books");
        System.out.println("enter 2 for adding the new book ");
        System.out.println("enter 3 for borrow the book");
        System.out.println("enter 4 for return the book");
        System.out.println("enter 5 for exit");
        int choice  = sc.nextInt();
        switch(choice){
            case 1 :MLibrary.display();
            break;
            case 2:
                MLibrary.addBook(sc);
              break;
            case 3:
                MLibrary.borrowbook(sc); 
            break;
            case 4:
                MLibrary.returnBook(sc);    
                break;
            case 5 :
                exit  = true;
                break;   
        }
       }

        
    }

}

     class Book{

        int bookId;
        String title;
        String bookAuthor;
        boolean isAvailable;
        Book(int bookId ,String title ,String bookAuthor,boolean isAvailable){
            this.bookId = bookId;
            this.bookAuthor =bookAuthor;
            this.title=title;
            this.isAvailable  =  isAvailable;

            

        }


    }
     class Library{
        List<Book> list  = new ArrayList<>();
        public void display(){
            System.out.println("Availabe books are");
          for(Book b:list){
            System.out.println("the book id :"+b.bookId+"and title is :"+b.title+"  bookAuthor is :  "+b.bookAuthor+" and is availablity is "+b.isAvailable);



          }

        }
        public void addBook(Scanner sc){
            System.out.println("Enter id:");
            int id  = sc.nextInt();
            sc.nextLine();
            System.out.println("enter title:");
            String title  = sc.next();
            System.out.println("enter book author :");
            String bookAuthor = sc.next();
             Book book = new Book(id,title,bookAuthor,true);
             list.add(book);
            System.out.println("Book is added successfully");


        }
        public void borrowbook(Scanner sc){
            int id  = sc.nextInt();
            for(Book  b : list){
                if(b.bookId==id && b.isAvailable==true){
                    
                    System.out.println("book found ");
                    b.isAvailable=false;
                    break;
                    

                }
                if(b.bookId==id && b.isAvailable==false){
                    System.out.println("book is already taken . ");
                    break;
                }
            }

        }
        public void  returnBook(Scanner sc){
            int id  = sc.nextInt();

            for(Book b : list){
                if(b.bookId==id&&b.isAvailable==false){
                    b.isAvailable=true;
                    System.out.println("Your book is submitted.");
                }
                  if(b.bookId==id&&b.isAvailable==true){
                    System.out.println("Check the id no please.");
            }

        }
    }
     }
    

