package aitu;

public class Student {
    private int id;
    private String firstname;
    private String lastname;
    private double[] grades;

    private static int nextId = 250001;
    private static String domain = "astanait.edu.kz";

    public Student() {
        this("John", "Wick", new double[0]);
    }

    public Student(String fn, String ln) {
        this(fn, ln, new double[0]);
    }

    public Student(String fn, String ln, double[] grades) {
        this.firstname = fn;
        this.lastname = ln;
        this.grades = grades;
        this.id = nextId++;
    }

    public int getId() { return id; }
    public String getFirstname() { return firstname; }
    public String getLastname() { return lastname; }

    public String getFullName() {
        return firstname + " " + lastname;
    }

    public double getGpa() {
        if (grades.length == 0) return 0;
        double sum = 0;
        for (double g : grades) sum += g;
        return sum / grades.length;
    }

    public boolean isHonors() {
        return getGpa() >= 3.5;
    }

    public String getEmail() {
        return id + "@" + domain;
    }

    public void addGrade(double grade) {
        double[] newArr = new double[grades.length + 1];
        for (int i = 0; i < grades.length; i++)
            newArr[i] = grades[i];
        newArr[grades.length] = grade;
        grades = newArr;
    }
}
