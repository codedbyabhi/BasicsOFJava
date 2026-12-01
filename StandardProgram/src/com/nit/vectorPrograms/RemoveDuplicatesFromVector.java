package com.nit.vectorPrograms;

import java.util.Scanner;
import java.util.Vector;

public class RemoveDuplicatesFromVector {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Vector<Integer> v1 = new Vector<Integer>();
		System.out.println("Enter Size of Vector : ");
		int size1 = sc.nextInt();
		System.out.println("Enter  vector element one by one : ");
		for (int i = 1; i <= size1; v1.add(sc.nextInt()), i++)
			;

		for (int i = 0; i < v1.size(); i++) {
			for (int j = i + 1; j < v1.size(); j++) {
				if (v1.get(i).equals(v1.get(j))) {
					v1.remove(j);
					j--;
				}
			}
		}

		System.out.println(v1);
	}

}
