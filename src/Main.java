public class Main {
    public static void main(String[] args) {
        Student sanjeevi = new Student("Sanjeevi Rajan", 15, 56.9f);
        System.out.printf("%s\n", sanjeevi.name);
        System.out.printf("%d\n", sanjeevi.rno);
        System.out.printf("%f", sanjeevi.marks);

        Student other = new Student(sanjeevi);

        System.out.printf("%s\n", other.name);
        System.out.printf("%d\n", other.rno);
        System.out.printf("%f", other.marks);
    }
}

class Student {
    int rno;
    float marks;
    String name;

    Student (Student other) {
        this.name = other.name;
        this.rno = other.rno;
        this.marks = other.marks;
    }

    Student (String name, int roll, float marks) {
        this.name = name;
        this.rno = roll;
        this.marks = marks;
    }
}