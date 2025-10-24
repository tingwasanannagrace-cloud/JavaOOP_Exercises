package student;

public class StudentMain {
    public static void main(String[] args) {
        Student student1 = new Student("Emma", "10th Grade");
        student1.addCourse("Math");
        student1.addCourse("Science");
        student1.removeCourse("Math");

        Student student2 = new Student("Liam", "11th Grade");
        student2.addCourse("English");
        student2.addCourse("History");

        System.out.println(student1.name + " - " + student1.grade);
        student1.displayCourses();

        System.out.println(student2.name + " - " + student2.grade);
        student2.displayCourses();
    }
}



    

