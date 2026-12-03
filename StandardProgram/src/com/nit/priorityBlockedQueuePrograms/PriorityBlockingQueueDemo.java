package com.nit.priorityBlockedQueuePrograms;

import java.util.PriorityQueue;

public class PriorityBlockingQueueDemo {
	public static void main(String[] args) throws InterruptedException {
		PriorityQueue<Integer> pq = new PriorityQueue<Integer>();
		Thread producer = new Thread(() -> {

			for (int i = 1; i <= 5; i++) {

				System.out.println("Producer adding : " + i);
				pq.add(Integer.valueOf(i));
				try {
					Thread.sleep(2000);
				} 
				catch (InterruptedException e) {

					System.out.println(e);
				}
			}
			System.out.println("Producer Thread Terminated");
		});
		Thread consumer = new Thread(() -> {
			   
			for (int i = 1; i <= 5; i++) {

				System.out.println("Consumer removed : " + i);
				pq.remove();
				
			}
			System.out.println("Consumer Thread Terminated");
		});

		producer.start();
		consumer.start();
		producer.join();
		consumer.join();

		System.out.println(pq);
	}
}
