import java.util.*;
public class library{
    static class Book{
        int bookId;
        String author;
        String title;
        Double price;

        public Book(int bookId, String author, String title, Double price){
            this.bookId = bookId;
            this.author = author;
            this.title = title;
            this.price = price;
        }

        public String toString() {
            return "[" + bookId + "] " + title + " (Rs. " + price + ")";
        }
    }
    static class BookNode{
        Book data;
        BookNode next;
        BookNode(Book data){
            this.data = data;
            this.next = null;
        }
    }
    static class HistoryNode{
        Book data;
        HistoryNode prev;
        HistoryNode next;
        HistoryNode(Book data){
            this.data = data;
        }
    }
    static class returnnode{
        Book data;
        returnnode next;
        returnnode(Book data){
            this.data = data;
        }
    }
    static class queuenode{
        String name;
        queuenode next;
        queuenode(String name){
            this.name = name;
        }
    }
    

    public static BookNode removeDuplicates(BookNode head) {
        BookNode current = head;
        while (current != null && current.next != null) {
            if (current.data.bookId == current.next.data.bookId) {
                current.next = current.next.next;
            } else {
                current = current.next;
            }
        }
        return head;
    }

    public static int searchByTitleRecursive(BookNode head, String query) {
        if (head == null)return 0;
        int count = 0;
        if (head.data.title.toLowerCase().contains(query.trim().toLowerCase())) {
            System.out.println("Found: " + head.data);
            count = 1;
        }
        return count + searchByTitleRecursive(head.next, query);
    }

    static class ReadingHistory {
        HistoryNode head;
        HistoryNode tail;
        public void addHistory(Book book) {
            HistoryNode newNode = new HistoryNode(book);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
        public boolean removeHistory(int bookId) {
            HistoryNode current = head;
            while (current != null) {
                if (current.data.bookId == bookId) {
                    if (current.prev != null) {
                        current.prev.next = current.next;
                    } else {
                        head = current.next;
                    }

                    if (current.next != null) {
                        current.next.prev = current.prev;
                    } else {
                        tail = current.prev;
                    }
                    return true;
                }
                current = current.next;
            }
            return false;
        }
        public void displayForward() {
            HistoryNode current = head;
            System.out.print("History (Forward): ");
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" <-> ");
                }
                current = current.next;
            }
            System.out.println();
        }
        public void displayBackward() {
            HistoryNode current = tail;
            System.out.print("History (Backward): ");
            while (current != null) {
                System.out.print(current.data);
                if (current.prev != null) {
                    System.out.print(" <-> ");
                }
                current = current.prev;
            }
            System.out.println();
        }
    }
    public static Book findBook(BookNode head, int id) {
        while (head != null) {
            if (head.data.bookId == id) {
                return head.data;
            }
            head = head.next;
        }
        return null;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("REMOVE DUPLICATES");
        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        BookNode head = null;
        BookNode tail = null;

        for (int i = 1; i <= n; i++) {
            System.out.println("\ndetails of Book " + i);

            System.out.print("Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Title: ");
            String title = sc.nextLine();

            System.out.print("Author: ");
            String author = sc.nextLine();

            System.out.print("Price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            Book book = new Book(id, title, author, price);
            BookNode newNode = new BookNode(book);
            if (head == null) {
                head = tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }
        head = removeDuplicates(head);
        System.out.println("\nUnique Catalog:");
        BookNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");

        System.out.println("\nRECURSIVE TITLE SEARCH");
        System.out.print("Enter title keyword to search: ");
        String query = sc.nextLine();
        int count = searchByTitleRecursive(head, query);
        System.out.println("Total Matches Found: " + count);
    

        System.out.println("\nBROWSING HISTORY");
        ReadingHistory history = new ReadingHistory();
        System.out.print("How many books to add in history? ");
        int h = sc.nextInt();
        for (int i = 1; i <= h; i++) {
            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();

            Book book = findBook(head, id);

            if (book != null) {
                history.addHistory(book);
            } else {
                System.out.println("Book not found");
            }
        }

        System.out.print("Enter Book ID to remove from history: ");
        int removeId = sc.nextInt();
        if (history.removeHistory(removeId)) {
            System.out.println("Book removed successfully");
        } else {
            System.out.println("Book not found in history");
        }
        history.displayForward();
        history.displayBackward();
    }

}