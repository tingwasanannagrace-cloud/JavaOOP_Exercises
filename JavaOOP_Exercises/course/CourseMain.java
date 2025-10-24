package course;

public class CourseMain {
    public static void main(String[] args) {
       
        Course course1 = new Course("IT Era", " Nico Cagape ", 3);
        course1.displayCourseDetails();

        System.out.println("\n---------------------------\n");

       
        OnlineCourse onlineCourse1 = new OnlineCourse("Java Programming", "Marivin Pedrosa", 4, "java", 25);
        onlineCourse1.displayCourseDetails();

        System.out.println("\n---------------------------\n");

        OnlineCourse onlineCourse2 = new OnlineCourse("Networking", "Phelmar Padona", 2, "Topology", 10);
        onlineCourse2.displayCourseDetails();
    }
}
    

