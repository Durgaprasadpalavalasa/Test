package com.nit.hk.project;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

 import com.nit.hk.project.*;
 
public class College {
	private static final String FILE_NAME ="Student.csv";
	
	public static void addStudent(Student student) {
		try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME,true))){
			bw.write(student.toString());
			bw.newLine();
			System.out.println("student added successfully");
			
		}catch(IOException e) {
			e.printStackTrace();
		}
		
	}
	public static void viewAllstudent() {
		try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))){
			
	   System.out.println("==========================");
			System.out.println("sno\tsname\tcourse\tfee");
	   System.out.println("==========================");
	   
	   String line;
	   while((line = br.readLine())!=null) {
		   String[] values = line.split(",");
		   
		   for(String value:values) {
			   System.out.println(value+"\t");
		   }
		   System.out.println();
	   }
		System.out.println("===================================");	
		
		}catch(IOException e) {
			System.out.println("No records found");
		}
	}
	public static void searchStudent(int sid) {
		boolean found = false;
		try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
			String line;
			while((line = br.readLine())!=null){
				String[] data = line.split(",");
			  if(Integer.parseInt(data[0])==sid) {
				  found=true;
				  System.out.println("student found->"+line);
				  
				  return;
			  }	
			}
		}catch(IOException e) {
			e.printStackTrace();
		}
		if(! found) {
			System.out.println("student not found");
		}
	}
	public static void deleteStudent(int sid) {
		StringBuffer sb = new StringBuffer();
		try(BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
			
			boolean deleted = false;
			String line;
			while((line = br.readLine())!=null) {
				String[] data = line.split(",");
			if(Integer.parseInt(data[0])==sid) {
				deleted = true;
				continue;
			}	
			sb.append(line);
			sb.append('\n');
			}
			if(deleted) {
				try(BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))){
					bw.write(sb.toString());
					bw.flush();
				}catch(IOException e) {
					e.printStackTrace();
				}
				System.out.println("student deleted suceessfully"); 
			}else {
				System.out.println("student not found");
			}
			
		}catch(IOException e) {
			e.printStackTrace();
		}
	}

}
