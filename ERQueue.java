package comision;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;



class ERQueue {
	 private PriorityQueue<Patient> queue = new PriorityQueue<>();

	 public void arrive(String name, int priority, String condition, String arrivalTime) {
		 Patient p = new Patient(name, priority, condition, arrivalTime);
	     queue.add(p);
	 }


	 public void treatNext() {
	     if (queue.isEmpty()) {
	    	 System.out.println("_______________________________________");
	         System.out.println("No patients to treat.");
	     } else {
	         Patient next = queue.poll(); 
	         System.out.println("_______________________________________");// remove highest priority
	         System.out.println(">>> Treating patient now...");
	         System.out.println("Treated: " + next);
	         System.out.println("_______________________________________");
	     }
	 }

	 public void displayQueue() {
		 System.out.println("");
	     System.out.println("\n=== UPDATED QUEUE ===");
	     System.out.println("_______________________________________");
	     System.out.println("Patients Waiting: " + queue.size());
	     System.out.println("");
	     

	     List<Patient> sorted = new ArrayList<>(queue);
	     Collections.sort(sorted);

	     for (int i = 0; i < sorted.size(); i++) {
	         System.out.println((i + 1) + ". " + sorted.get(i));
	     }
	     System.out.println("_______________________________________");
	 }
	}

