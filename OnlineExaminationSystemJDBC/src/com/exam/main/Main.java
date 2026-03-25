package com.exam.main;

import java.util.Scanner;
import com.exam.dao.ExamDAO;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Exam Started...\n");

        ExamDAO exam = new ExamDAO();
        exam.startExam();
    }


}
