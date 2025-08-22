package com.example.StdentCrud.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StdentCrud.entity.Student;

@RestController
@RequestMapping("stud")
public class StudentController {
	@GetMapping("{kod_Id}")
	public Student getStudentInfo(@PathVariable String kod_Id) {
		Student st = new Student(kod_Id,"Sumon",24);
		return st;
	}
}
