package classconceptsefall2025;

import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students = new ArrayList<>();
   
    void addStudent(Student s){
        // Duplicate value checker
        for (Student st : students) {
            if (st.getRollNumber() == s.getRollNumber()) {
                System.out.println("Student with this roll number already exists!");
                return;
            }
        }
        students.add(s);
        System.out.println("Student added successfully!");
    }

    void updateMarks(int rollNo, int[] newMarks){
        for (Student s : students) {
            if (s.getRollNumber() == rollNo) {
                s.setMarks(newMarks);
                System.out.println("Marks updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    void removeStudent(int rollNo){
        for (Student s : students) {
            if (s.getRollNumber() == rollNo) {
                students.remove(s);
                System.out.println("Student removed successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    void viewAllStudents(){
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        for(Student s : students){
            s.displayStudent();
        }
    }

    void searchStudent(int rollNo){
        for(Student s : students){
            if(s.getRollNumber() == rollNo) {
                s.displayStudent();
                return;
            }
        }
        System.out.println("Student not found!");
    }

    void highestScorer(){
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        Student top = students.get(0);
        for (Student s : students) {
            if (s.getAverageMarks() > top.getAverageMarks()) {
                top = s;
            }
        }
        System.out.println("Highest Scorer:");
        top.displayStudent();
    }

    void classAverage(){
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        double sum = 0;
        for (Student s : students) {
            sum += s.getAverageMarks();
        }
        double avg = sum / students.size();
        System.out.println("Class Average: " + avg);
    }
}
