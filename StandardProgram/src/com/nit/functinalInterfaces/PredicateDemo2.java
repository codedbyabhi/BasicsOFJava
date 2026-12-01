package com.nit.functinalInterfaces;

import java.util.function.Predicate;

public class PredicateDemo2 {
	public static void main(String[] args) {
		
		Predicate<Integer> isEven = num -> num %2 == 0;
		
		//Predicate has a Abstract Method called test().
		//its return type is boolean.
		//Predicate purpose is Check a condition and returns true or false.
		
		System.out.println(isEven.test(10));
		System.out.println(isEven.test(15));
	}

}
