package com.klu.skill7.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klu.skill7.model.Course;
import com.klu.skill7.service.CourseService;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService service;

    // Add course
    @PostMapping
    public ResponseEntity<?> addCourse(@RequestBody Course course) {

        service.addCourse(course);
        return new ResponseEntity<>("Course Added Successfully", HttpStatus.CREATED);
    }

    // View all courses
    @GetMapping
    public ResponseEntity<List<Course>> getCourses() {

        return new ResponseEntity<>(service.getAllCourses(), HttpStatus.OK);
    }

    // Update course
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCourse(@PathVariable int id, @RequestBody Course course) {

        Course updated = service.updateCourse(id, course);

        if(updated == null)
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);

        return new ResponseEntity<>("Course Updated", HttpStatus.OK);
    }

    // Delete course
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCourse(@PathVariable int id) {

        boolean deleted = service.deleteCourse(id);

        if(!deleted)
            return new ResponseEntity<>("Course Not Found", HttpStatus.NOT_FOUND);

        return new ResponseEntity<>("Course Deleted", HttpStatus.OK);
    }

    // Search by title
    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchCourse(@PathVariable String title) {

        List<Course> list = service.searchByTitle(title);

        if(list.isEmpty())
            return new ResponseEntity<>("No Course Found", HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}