import aitu.Student;

void main() {
    Student[] students = new Student[3];
    Random r = new Random();

    students[0] = new Student("Ali", "Khan");
    students[1] = new Student("Aruhan", "Nur");
    students[2] = new Student("Dias", "Bek");

    for (Student s : students) {
        for (int i = 0; i < 5; i++)
            s.addGrade(2 + r.nextDouble() * 2);
    }

    for (Student s : students) {
        IO.println(
                s.getId() + " " +
                        s.getFullName() + " " +
                        s.getEmail() + " " +
                        s.getGpa()
        );
    }
}
