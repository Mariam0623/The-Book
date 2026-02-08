class Book {
    String title;
    String auther;
    int pages;

    Book(String title, String auther, int pages) {
        this.title = title;
        this.auther = auther;
        this.pages = pages;
    }

}

class Person {
    String name;
     int age;

    Person(String name, int age ) {
        this.name = name;
        this.age = age;
    }
    void displayinfo(){
        System.out.println("Name: " + name);
        System.out.println("Age" + age);

    }

}
class Student extends Person{
    String major;
    Student(String name, int age, String major) {
        super(name,age);
        this.major = major;
    }
    String getmajor() {
        return major;
    }
    @Override
    void displayinfo(){
        super.displayinfo();
        System.out.println("major" + major);
    }
}

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Nara" ,20, "Biology");

        System.out.println("\nStudent Info:");
        student.displayinfo();
        
    }
}

