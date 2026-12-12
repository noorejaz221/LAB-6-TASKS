import java.util.Scanner;

class Publication {
    private String title;
    private double price;

    void set(String t, double p) {
        title = t;
        price = p;
    }

    String getTitle() { return title; }
    double getPrice() { return price; }

    void display() {
        System.out.println("Title : " + title);
        System.out.println("Price : " + price);
    }
}

class Book extends Publication {
    private int pageCount;

    void set(String t, double p, int pc) {
        super.set(t, p);
        pageCount = pc;
    }

    int getPageCount() { return pageCount; }

    void display() {
        super.display();
        System.out.println("Pages : " + pageCount);
    }
}

class Tape extends Publication {
    private double playingTime; // minutes

    void set(String t, double p, double pt) {
        super.set(t, p);
        playingTime = pt;
    }

    double getPlayingTime() { return playingTime; }

    void display() {
        super.display();
        System.out.println("Playing Time : " + playingTime + " minutes");
    }
}

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Book data");
        System.out.print("Title: ");
        String bt = sc.nextLine();
        System.out.print("Price: ");
        double bp = sc.nextDouble();
        System.out.print("Page count: ");
        int pages = sc.nextInt();
        sc.nextLine();

        Book book = new Book();
        book.set(bt, bp, pages);

        System.out.println("\nEnter Tape data");
        System.out.print("Title: ");
        String tt = sc.nextLine();
        System.out.print("Price: ");
        double tp = sc.nextDouble();
        System.out.print("Playing time (minutes): ");
        double time = sc.nextDouble();

        Tape tape = new Tape();
        tape.set(tt, tp, time);

        System.out.println("\n--- Book ---");
        book.display();
        System.out.println("\n--- Tape ---");
        tape.display();

        sc.close();
    }
}
