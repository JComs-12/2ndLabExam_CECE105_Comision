package comision;

import java.util.*;


	class Patient implements Comparable<Patient> {
	 // private fields
	 private String name;
	 private int priority;
	 private String condition;
	 private String arrivalTime;

	 // Constructor
	 public Patient(String name, int priority, String condition, String arrivalTime) {
	     this.name = name;
	     this.priority = priority;
	     this.condition = condition;
	     this.arrivalTime = arrivalTime;
	 }

	 // Getters (to access private fields safely)
	 public String getName() {
	     return name;
	 }

	 public int getPriority() {
	     return priority;
	 }

	 public String getCondition() {
	     return condition;
	 }

	 public String getArrivalTime() {
	     return arrivalTime;
	 }
	 
	// Comparable: who comes first
	 @Override
	 public int compareTo(Patient other) {
	     if (this.priority != other.priority) {
	         return this.priority - other.priority;
	     }
	     return this.arrivalTime.compareTo(other.arrivalTime);
	 }

	 @Override
	 public String toString() {
	     return "[P" + priority + "] " + name + " - " + condition + " (" + arrivalTime + ")";
	 }
	} 
