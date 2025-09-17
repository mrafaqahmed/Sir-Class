package classconceptsefall2025;

import java.util.Scanner;

public class ClassConceptSEFall2025 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;
        StudentManager sm = new StudentManager();
        char ch;
        
        do{
            System.out.println("Welcome to Student Grade Management System\n" +
                            "1. Add Student\n" +
                            "2. Update Marks\n" +
                            "3. Remove Student\n" +
                            "4. View All Students\n" +
                            "5. Search Student\n" +
                            "6. Highest Scorer\n" +
                            "7. Class Average\n" +
                            "8. Exit");
        
            System.out.print("Choose an option: ");
            choice = input.nextInt();

            switch(choice){
                case 1:
                    int[] m = new int[3];
                    System.out.print("Enter Roll No: ");
                    int r = input.nextInt();
                    System.out.print("Enter Name : ");
                    String n = input.next();
                    
                   
                    for(int i = 0; i < 3; i++){
                        System.out.print("Enter Marks in Subject # "+(i+1)+" : ");
                        m[i] = input.nextInt();   
                    }
                    sm.addStudent(new Student(n,r,m));
                    break;

                case 2:
                    System.out.print("Enter Roll No to update marks: ");
                    int upd = input.nextInt();
                    int[] newMarks = new int[3];
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Enter new marks for Subject #"+(i+1)+": ");
                        newMarks[i] = input.nextInt();
                    }
                    sm.updateMarks(upd, newMarks);
                    break;

                case 3:
                    System.out.print("Enter Roll No to remove: ");
                    int rem = input.nextInt();
                    sm.removeStudent(rem);
                    break;

                case 4:
                    sm.viewAllStudents();
                    break;

                case 5:
                    System.out.print("Enter roll # to search: ");
                    int rn = input.nextInt();
                    sm.searchStudent(rn);
                    break;

                case 6:
                    sm.highestScorer();
                    break;

                case 7:
                    sm.classAverage();
                    break;

                case 8:
                    System.out.println("Exiting program...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
            
            System.out.print("Do you want to run again (Y/N) : ");
            ch = input.next().charAt(0);
        } while(ch == 'Y' || ch == 'y');
        
        input.close();
    }
}
