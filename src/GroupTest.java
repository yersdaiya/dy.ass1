import aitu.Group;
import aitu.Student;

void main() {
    Group g = new Group("AITU-11");

    Student s1 = new Student("Dana", "A");
    s1.addGrade(4);
    s1.addGrade(4);

    Student s2 = new Student("Madi", "B");
    s2.addGrade(3);

    g.addStudent(s1);
    g.addStudent(s2);

    IO.println(g);
    g.printHallOfFame();
}

