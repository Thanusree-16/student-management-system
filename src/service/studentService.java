package service;

import java.util.ArrayList;
import java.util.Scanner;

import model.Student;
public class StudentService {
	ArrayList<Student>list=new ArrayList<>();
	Scanner sc=new Scanner(System.in);
	public void addStudent() {
			System.out.println("Enter id: ");
			int id=sc.nextInt();
			
			System.out.println("Enter Name: ");
			String name=sc.nextLine();

			System.out.println("Age: ");
			int age=sc.nextInt();
			
			Student s= new Student(id, name, age);
			list.add(s);
			System.out.println("Student added successfully");
		
	}
	public void ViewStudent()
	{
		if(list.isEmpty()) {
			System.out.println("No students found");
			return;
		}
		for(Student s:list)
		{
			s.display();
		}
	}
	public void updateStudent() {
		int id=sc.nextInt();
		boolean found=false;
		for(Student s:list)
		{
			if(s.getId()==id)
			{
				sc.nextLine();
				System.out.print("Enter new name");
				String name=sc.next();
				System.out.println("enter new age");
				int age=sc.nextInt();
				s.setName(name);
				s.setAge(age);
				System.out.println("Student data updated successfully");
				found=true;
			}
		}
		if(!found) {
			System.out.println("Student not found");
		}
	}
//delete{
	public void deleteStudent() {
		System.out.print("Enter student id to delete");
		int id=sc.nextInt();
		boolean found=false;
		for(Student s:list)
		{
			if(s.getId()==id)
			{
				list.remove(s);
				System.out.println("Student deleted Successfully");
				found=true;
				break;
				
			}
		}if(!found)
		{
			System.out.println("Student not found");
		}
	}
}