import java.util.Date;

class Person {
    protected String name, address, phone, email;

    Person(String n, String a, String p, String e) {
        name = n;
        address = a;
        phone = p;
        email = e;
    }

    void display() {
        System.out.println("Name    : " + name);
        System.out.println("Address : " + address);
        System.out.println("Phone   : " + phone);
        System.out.println("Email   : " + email);
    }
}

class Student extends Person {
    private String status; // freshman, sophomore, junior, senior

    Student(String n, String a, String p, String e, String s) {
        super(n, a, p, e);
        status = s;
    }

    void display() {
        System.out.println("--- Student ---");
        super.display();
        System.out.println("Status  : " + status);
    }
}

class Employee extends Person {
    protected String office;
    protected double salary;
    protected Date dateHired;

    Employee(String n, String a, String p, String e, String o, double s, Date d) {
        super(n, a, p, e);
        office = o;
        salary = s;
        dateHired = d;
    }

    void display() {
        super.display();
        System.out.println("Office  : " + office);
        System.out.println("Salary  : " + salary);
        System.out.println("Hired   : " + dateHired);
    }
}

class Faculty extends Employee {
    private String officeHours, rank;

    Faculty(String n, String a, String p, String e, String o, double s, Date d,
            String oh, String r) {
        super(n, a, p, e, o, s, d);
        officeHours = oh;
        rank = r;
    }

    void display() {
        System.out.println("--- Faculty ---");
        super.display();
        System.out.println("Office Hours: " + officeHours);
        System.out.println("Rank        : " + rank);
    }
}

class Staff extends Employee {
    private String title;

    Staff(String n, String a, String p, String e, String o, double s, Date d, String t) {
        super(n, a, p, e, o, s, d);
        title = t;
    }

    void display() {
        System.out.println("--- Staff ---");
        super.display();
        System.out.println("Title   : " + title);
    }
}

public class Task1 {
    public static void main(String[] args) {
        Person p = new Person("Ali", "Lahore", "0300-1111111", "ali@mail.com");
        System.out.println("--- Person ---");
        p.display();

        Student s = new Student("Sara", "Lahore", "0301-2222222", "sara@mail.com", "Junior");
        s.display();

        Faculty f = new Faculty("Dr. Ahmed", "Lahore", "0302-3333333", "ahmed@mail.com",
                "Room 12", 150000, new Date(), "Mon-Wed 10-12", "Professor");
        f.display();

        Staff st = new Staff("Bilal", "Lahore", "0303-4444444", "bilal@mail.com",
                "Admin Block", 60000, new Date(), "Clerk");
        st.display();
    }
}
