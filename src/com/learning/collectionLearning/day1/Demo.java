package com.learning.collectionLearning.day1;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Objects;
import java.util.stream.Collectors;

// Find second highest in class
public class Demo {
    public static void main(String[] args) {
        // Create the list
        List<Student> studentList = new ArrayList<>();
        // adding elements
        studentList.add(new Student(101,"Hemant", 334));
        studentList.add(new Student(103,"Vasant", 403));
        studentList.add(new Student(105,"Shree", 474));
        studentList.add(new Student(104,"Sharad", 362));
        studentList.add(new Student(102,"Varsha", 339));
        // StreamAPI
        List<Student> secondStudent = studentList
                .stream()
                .filter(Objects::nonNull)
                .sorted(Comparator.comparingInt(Student::getTotalMarks).reversed())
                .skip(1)
                .limit(1)
                .collect(Collectors.toList());

        System.out.println(secondStudent);
    }
}
