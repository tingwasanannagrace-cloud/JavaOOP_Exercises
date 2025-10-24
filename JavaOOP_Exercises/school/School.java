package school;

import java.util.ArrayList;
import java.util.List;

public class School {
    private List<String> students;
    private List<String> teachers;
    private List<String> classes;

    public School() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
        classes = new ArrayList<>();
    }

    
    public List<String> getStudents() { return students; }
    public void setStudents(List<String> students) { this.students = students; }

    public List<String> getTeachers() { return teachers; }
    public void setTeachers(List<String> teachers) { this.teachers = teachers; }

    public List<String> getClasses() { return classes; }
    public void setClasses(List<String> classes) { this.classes = classes; }

    
    public void addStudent(String name) {
        students.add(name);
        System.out.println(name + " added as student.");
    }

    public void removeStudent(String name) {
        students.remove(name);
        System.out.println(name + " removed from students.");
    }

    public void addTeacher(String name) {
        teachers.add(name);
        System.out.println(name + " added as teacher.");
    }

    public void removeTeacher(String name) {
        teachers.remove(name);
        System.out.println(name + " removed from teachers.");
    }

    public void createClass(String className) {
        classes.add(className);
        System.out.println("Class created: " + className);
    }
}
    

