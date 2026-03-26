import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class gradeTracker {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        ArrayList<Integer> grades = new ArrayList<>();

        int choice;

        while (true) { 

        System.out.println("1. Add Grades");
        System.out.println("2. View Grades");
        System.out.println("3. Find Average Grade");
        System.out.println("4. Find Highest Grade");
        System.out.println("5. Remove Grade");
        System.out.println("6. Exit");

        choice = input.nextInt();
        input.nextLine();

        switch (choice){

            case 1 -> addGrade(input, grades);
            case 2 ->viewGrades(grades);
            case 3 ->System.out.println("Average Grade is: " + findMean(grades));
            case 4 ->System.out.println("Maximum Value " + findMaximum(grades));
            case 5 ->removeGrade(input, grades);
            case 6 -> {
                System.out.println("Thanks for using");
                return;
            }

          }
     
        }
    
  }
  
  
  
  
  
  public static void addGrade(Scanner input, ArrayList<Integer> grades) {

    Integer grade;

    do {
      System.out.println("Grade You Would Like To Enter: ");
      grade = input.nextInt();
      input.nextLine();

      if (grade < 0 || grade > 100) {
        System.out.println("Invalid input try again");
      }
      
    } while (grade < 0 || grade > 100);

    grades.add(grade);
    System.out.println("Grade Successfully Added");


  }

  
  
  
  
  public static void viewGrades (ArrayList<Integer> grades) {
    
    System.out.println("Showing Grades");

    if (grades.isEmpty()) {
      System.out.println("No grades at the moment sorry");
    }
    else {
      for (int i = 0; i < grades.size(); i++) {
        System.out.println(i + 1 + ". " + grades.get(i));
      }
    }
  }
  

  
  
  
  public static double findMean (ArrayList<Integer> grades) {
    
    Integer sum = 0;

   if (grades.isEmpty()) {
   System.out.println("No grades available");
   return 0;
   }
   
    for (int i = 0; i < grades.size(); i++) {
        sum += grades.get(i);
      }
   
    double  mean = (double)sum / grades.size();

    return mean;
  }

  
  
  
  public static Integer findMaximum (ArrayList<Integer> grades) {
    Integer maximum = 0;
    if (grades.isEmpty()) {
   System.out.println("No grades available");
   return 0;
   }
   else {
      maximum = Collections.max(grades);
      }
    return maximum;    
   }




  
  
  
  public static void removeGrade (Scanner input,ArrayList<Integer> grades) {
    
    int gradetoRemove;

    for (int i = 0; i < grades.size(); i++) {
        
      System.out.println(i + 1 + ". " + grades.get(i));
     
    }


    System.out.println("Which grade to remove: ");
    
    gradetoRemove = input.nextInt();
    input.nextLine();

    if (grades.isEmpty()) {

   System.out.println("No grades available");

   }
   else if (gradetoRemove < 1 || gradetoRemove > grades.size()) {

       System.out.println("Invalid index");

   }
   else {

    grades.remove(gradetoRemove - 1);

     System.out.println("Grade Successfully removed");

    }


  }

}














 

