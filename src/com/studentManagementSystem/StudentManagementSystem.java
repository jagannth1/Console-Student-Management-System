package com.studentManagementSystem;

import java.util.InputMismatchException;
import java.util.Scanner;

class StudentManagementSystem{
	
	  private Student[] students = new Student[100];
	  private int studentCount = 0;
	  private Scanner sc = new Scanner(System.in);
	  
	  public int readInt() {
		    while (true) {
		        try {
		            int value = sc.nextInt();
		            sc.nextLine();
		            return value;
		        } catch (InputMismatchException e) {
		            System.err.println("Invalid input! Please enter a number.");
		            sc.next();
		        }
		    }
		}
	  public void addStudent() {
		  if(studentCount >= students.length) {
			    System.out.println("Student List is Full!");
			    return;
			}
		  
//		  Scanner sc = new Scanner(System.in);
		  
		  String sName;

		  do {
		      System.out.println("Enter Student Name");
		      sName = sc.nextLine().trim();

		      if(sName.isEmpty()) {
		          System.out.println("Name cannot be empty!");
		      }

		  } while(sName.isEmpty());
		  
		int sId;
		
		while(true) {
			  System.out.println("Enter Student ID");
			  sId = readInt();
			  
			  boolean idExists = false;
			  
			  for(int i = 0; i < studentCount; i++) {
				  if(students[i].getStudentId() == sId) {
					  idExists = true;
					  break;
				  }
			  }
			  if(idExists) {
				  System.out.println("Student ID already Exists!");
			  }else {
				  break;
			  }
		}
		  
		 int sMarks;
		 
		 do {
			 System.out.println("Enter Student Marks (0-100)");
			 sMarks = readInt();
			 
			 if(sMarks < 0 || sMarks > 100) {
				 System.err.println("Invalid Marks! Enter marks between 0 and 100.");
			 }
		 }while(sMarks < 0 || sMarks > 100);
		
		  Student s2 = new Student(sName,sId,sMarks);
		  
		  students[studentCount] = s2;
		  studentCount++; 
		  System.out.println("Student Added Successfully");
	  }
	  
	 public void display() {
		  if(studentCount == 0) {
			  System.err.println("No Student Found");
			  return;
		  }
		  
		  for(int i = 0; i < studentCount; i++) {
			  System.out.println("Student Name: " + students[i].getStudentName());
			  System.out.println("Student ID: " + students[i].getStudentId());
			  System.out.println("Student Marks: " + students[i].getStudentMarks());
			  System.out.println("Student Grade: " + students[i].calculateGrade());
			  
			  System.out.println("--------------------------------------------");
		  }
		  
	  }
	  
	  public void searchStudent() {
//		  Scanner sc = new Scanner(System.in);
		  
		  System.out.println("Enter Student ID to Search");
		  int stdId = readInt();
		  
		  for(int i = 0; i < studentCount; i++) {
			  if(students[i].getStudentId() == stdId) {
				  System.out.println("Student found");
				  
				  System.out.println("Student Name: " + students[i].getStudentName());
				  System.out.println("Student ID: " + students[i].getStudentId());
				  System.out.println("Student Marks: " + students[i].getStudentMarks());
				  System.out.println("Student Grade: " + students[i].calculateGrade());
				  return;
			  }
		  }
		  System.err.println("Student Not Found");
		  
	  }
	  
	  public void updateStudent() {
//		  Scanner sc = new Scanner(System.in);
		  
		  System.out.println("Enter Student ID to Update");
		  int updateID = readInt();
		  
		  for(int i = 0; i < studentCount; i++) {
			  if(students[i].getStudentId() == updateID) {
				 	  
				  System.out.println("\nCurrent Student Details:");
				  System.out.println("Student Name: " + students[i].getStudentName());
				  System.out.println("Student ID: " + students[i].getStudentId());
				  System.out.println("Student Marks: " + students[i].getStudentMarks());
				  System.out.println("Student Grade: " + students[i].calculateGrade());
				  
				  String newName;
				  do {
				    System.out.println("Enter New Name");
					newName = sc.nextLine().trim();
					if(newName.isEmpty()) {
						System.err.println("Name Cannot be Empty!");
					}
				  }while(newName.isEmpty());
				  
					students[i].setStudentName(newName);
				  
				 int newMarks;
				 
				 do {
					 System.out.println("Enter new Marks");
					  newMarks = readInt();
					  
					  if(newMarks < 0 || newMarks > 100) {
						  System.err.println("Invalid Marks! Enter marks between 0 and 100.");		  
					  }
					  
				 }while(newMarks < 0 || newMarks > 100);
				 
				  students[i].setStudentMarks(newMarks);
				  
				  System.out.println("Student Updated Successfully");
				  System.out.println("Student Name: " + students[i].getStudentName());
				  System.out.println("Student ID: " + students[i].getStudentId());
				  System.out.println("Student Marks: " + students[i].getStudentMarks());
				  System.out.println("Student Grade: " + students[i].calculateGrade());
				  return;
			  }
		  }

		  System.err.println("Student Not Found");
	  }
	  
	  public void deleteStudent() {
//		  Scanner sc = new Scanner(System.in);
		  
		  System.out.println("Enter the Student ID to delete");
		  int dltId = readInt();
		  
		  for(int i = 0;i < studentCount; i++) {
			  if(students[i].getStudentId() == dltId) {
				  
				  for(int j = i; j < studentCount - 1; j++) {
					  students[j] = students[j+1];
				  }
				  
				  students[studentCount - 1] = null;
				  
				  studentCount--;
				  
				  System.out.println("Student Deleted Successfully");
				  
				  return;
			  }
		  }
		  System.err.println("Student Not Found");
	  }
	public static void main(String[] args) {
//		Scanner sc = new Scanner(System.in);
		
		StudentManagementSystem sms = new StudentManagementSystem();
		
		int choice;
		
		do {
			System.out.println("\n======== Student Management System ========");
			System.out.println("1. Add Student");
			System.out.println("2. Display Student");
			System.out.println("3. Search Student");
			System.out.println("4. Update Student");
			System.out.println("5. Delete Student");
			System.out.println("6. Exit");
			
			System.out.println("Enter your choice: ");
			choice = sms.readInt();
			
			switch(choice) {
			case 1 : sms.addStudent();
			break;
			
			case 2 : sms.display();
			break;
			
			case 3 : sms.searchStudent();
			break;
			
			case 4: sms.updateStudent();
			break;
			
			case 5: sms.deleteStudent();
			break;
			
			case 6: System.out.println("Thank you");
			break;
			
			default: System.err.println("Invalid Choice");
			}
		}while(choice !=6);
			
	}
}