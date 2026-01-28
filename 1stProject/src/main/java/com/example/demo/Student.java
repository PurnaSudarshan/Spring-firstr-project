package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Student {
		int id = 101;
		String name = "Purna";
		 
		public Student() {
			// TODO Auto-generated constructor stub
		}

		public Student(int id, String name) {
			super();
			this.id = id;
			this.name = name;
		}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}
		
}
