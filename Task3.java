class Computer {
    protected int wordSize;      // bits
    protected int memorySize;    // MB
    protected int storageSize;   // MB
    protected int speed;         // MHz

    Computer() {
        wordSize = 0;
        memorySize = 0;
        storageSize = 0;
        speed = 0;
    }

    Computer(int w, int m, int st, int sp) {
        wordSize = w;
        memorySize = m;
        storageSize = st;
        speed = sp;
    }

    void display() {
        System.out.println("Word Size    : " + wordSize + " bits");
        System.out.println("Memory Size  : " + memorySize + " MB");
        System.out.println("Storage Size : " + storageSize + " MB");
        System.out.println("Speed        : " + speed + " MHz");
    }
}

class Laptop extends Computer {
    private double length, width, height, weight;

    Laptop() {
        super();
        length = 0;
        width = 0;
        height = 0;
        weight = 0;
    }

    Laptop(int w, int m, int st, int sp, double l, double wd, double h, double wt) {
        super(w, m, st, sp);
        length = l;
        width = wd;
        height = h;
        weight = wt;
    }

    void display() {
        super.display();
        System.out.println("Length       : " + length + " cm");
        System.out.println("Width        : " + width + " cm");
        System.out.println("Height       : " + height + " cm");
        System.out.println("Weight       : " + weight + " kg");
    }
}

public class Task3 {
    public static void main(String[] args) {
        System.out.println("--- Default Computer ---");
        Computer c1 = new Computer();
        c1.display();

        System.out.println("\n--- Computer ---");
        Computer c2 = new Computer(64, 8192, 512000, 3200);
        c2.display();

        System.out.println("\n--- Default Laptop ---");
        Laptop l1 = new Laptop();
        l1.display();

        System.out.println("\n--- Laptop ---");
        Laptop l2 = new Laptop(64, 16384, 1024000, 2800, 35.5, 24.0, 2.0, 1.8);
        l2.display();
    }
}
