package com.velocity.arraylist;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		
		try {
			
			Scanner sc = new Scanner(System.in);
			
			NumbersImpl ni = new NumbersImpl();
			
			boolean exit = true;
			
			while(exit) {
				System.out.println("1. Add Number\n"
						+ "2.Remove Number By Index\n"
						+ "3.Display Numbers\n"
						+ "4.Exit");
				System.out.println("Enter Choice : ");
				int choice = sc.nextInt();
				switch(choice) {
				case 1:
					System.out.println("Enter Number : ");
					ni.add(sc.nextInt());
					break;
					
				case 2:
					System.out.println("Enter Index Number : ");
					ni.remove(sc.nextInt());
					break;
					
				case 3:
					ni.display();
					break;
					
				case 4:
					exit = false;
					break;
					
				}
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}

	}

}
