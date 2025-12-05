package StudentGradeSystem;
import java.util.Scanner;
 class student{
	String Name;
     int  Mark[] = new int[3];
     int avg;
     String Grade;
  
     void Grade() {
    	 int sum=0;
    	 for(int i =0;i<=2;i++) {
    		sum = sum+Mark[i]; 
    	 }
    	 avg=sum/3;
         if(avg>=70 && avg<=100) {
    		 Grade ="Grade A";
    	 }else if(avg>=50 && avg<70) {
    		 Grade = "Grade B";
    	 }else if(avg>=35 && avg<50) {
    	     Grade = "Grade C";
    	 }else {
    		 Grade = "Fail";
    	 }
     }
     void display() {
        	 System.out.println("------Student Report-------");
        	 System.out.println("Name : "+Name);
        	 System.out.println("Average: "+avg);
        	 System.out.println("Grade: "+Grade);
        	 System.out.println("---------------------------");
         }
 }	

    public class GradeSystem {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter number of students:");
	int n = sc.nextInt();
	sc.nextLine();
	student[] students = new student[n];
	for(int i = 0; i<n; i++) {
        students[i] = new student();
        System.out.print("Enter name of student " + (i+1) + ": ");
        students[i].Name = sc.nextLine();

        System.out.println("Enter marks of 3 subjects for " + students[i].Name + ":");
        for(int j = 0; j < 3; j++) {
            students[i].Mark[j] = sc.nextInt();
        }
        sc.nextLine(); 
        students[i].Grade(); 
    }
    System.out.println("======Student Reports=====");
    for(int i = 0; i < n; i++) {
        students[i].display();
    }

    sc.close();
}

	}