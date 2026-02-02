package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	Laptop ref;
	void study() {
		System.out.println("Student is studying");
	}
	void useLaptop() {
		ref.work();
	}
	// using setter injection macha
	@Autowired
	public void SetRef(Laptop ref) {
		this.ref = ref;
	}

}
