package com.nit.priorityBlockedQueuePrograms;

import java.util.ArrayList;
import java.util.concurrent.PriorityBlockingQueue;

public class PriorityBlockingQueueDemo2 {
	public static void main(String[] args) {
		PriorityBlockingQueue<Integer> pb = new PriorityBlockingQueue<>();
		pb.add(12);
		pb.add(40);
		pb.add(30);
		ArrayList<Integer> al = new ArrayList<Integer>();
		pb.drainTo(al);
		System.out.println(al);
//		System.out.println(pb.poll(2, TimeUnit.SECONDS));
	}
}
