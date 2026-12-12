class Student {
    String name;
    int age;
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}
public class StudentDemo {
    public static void main(String[] args) {
        Student student = new Student();
        student.name = "Praveen";
        student.age = 21;
        student.display();
    }
}
