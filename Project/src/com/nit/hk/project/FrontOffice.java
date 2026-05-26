package com.nit.hk.project;
import java.util.Scanner;
import com.nit.hk.project.*;

public class FrontOffice {
	public static void main(String[] args) {
		
		Scanner scn = new Scanner(System.in);
		while(true) {
			System.out.println("\n===Student Management System===");
			
			System.out.println("1.Add student");
			System.out.println("2.view All student");
			System.out.println("3.search student");
			System.out.println("4.delete student");
			System.out.println("5.Exit");
			
			System.out.println("choose an option");
			int choice = scn.nextInt();scn.nextLine();
			
			switch(choice) {
			case 1: {
				System.out.println("Enter sid:");
				int sid = scn.nextInt(); scn.nextLine();
				
				System.out.println("Enter sname:");
				String sname = scn.nextLine();
				
				System.out.println("Enter Course");
				String Course = scn.nextLine();
				
				System.out.println("Enter fee");
				double fee = scn.nextDouble(); scn.nextLine();
				
				Student student = new Student(sid, sname , Course, fee);
				
				College.addStudent(student);
				break;
			}
			case 2:{
				College.viewAllstudent();
				break;
			}
			case 3:{
				System.out.println("enter student ID to search:");
				int sid = scn.nextInt();
				College.searchStudent(sid);
				break;
			}
			case 4:
			System.out.println("enter student ID to delete");
			
			int sid = scn.nextInt();
			College.deleteStudent(sid);
			break;
			
			
			case 5:
			System.out.println("exiting..GoodBye");
			scn.close();
			System.exit(0);
			break;
			
			default :
                System.out.println("Invalid choice! try again");
		}
	}

}
}
