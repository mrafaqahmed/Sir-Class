package classconceptsefall2025;

public class Student {
    String name;
    int rollNumber;
    int[] marks = new int[3];
    
    Student(){
        name = "";
        rollNumber = 0;
        marks[0] = 0;
        marks[1] = 0;
        marks[2] = 0;
    }
    Student(String name, int rollNumber, int[] marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    int getRollNumber() {
        return rollNumber;
    }

    int getTotalMarks(){
        return (marks[0] + marks[1] + marks[2]);
    }

    double getAverageMarks(){
        return getTotalMarks() / 3.0;   // use 3.0 for decimal division
    }

    void setMarks(int[] marks){
        this.marks = marks;
    }

    void displayStudent(){
        System.out.println("Roll # " + this.rollNumber);
        System.out.println("Name : " + this.name);
        System.out.println("Subject # 1 : " + this.marks[0]);
        System.out.println("Subject # 2 : " + this.marks[1]);
        System.out.println("Subject # 3 : " + this.marks[2]);
        System.out.println("Total: " + getTotalMarks() + " | Average: " + getAverageMarks());
        System.out.println("---------------------");
    }
}
