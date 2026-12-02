package com.staticvariable;

public class Student {

	int id;
	String name;

	// Static variable
	static String college = "PCU";

	Student(int id, String name) {
		this.id = id;
		this.name = name;
	}

	void display() {
		System.out.println("ID      : " + id);
		System.out.println("Name    : " + name);
		System.out.println("College : " + college);
	}
}
