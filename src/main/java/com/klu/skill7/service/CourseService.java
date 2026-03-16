package com.klu.skill7.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.skill7.model.Course;

@Service
public class CourseService {

    List<Course> courseList = new ArrayList<>();

    public List<Course> getAllCourses() {
        return courseList;
    }

    public Course addCourse(Course course) {
        courseList.add(course);
        return course;
    }

    public Course updateCourse(int id, Course newCourse) {

        for(Course c : courseList) {
            if(c.getCourseId() == id) {
                c.setTitle(newCourse.getTitle());
                c.setDuration(newCourse.getDuration());
                c.setFee(newCourse.getFee());
                return c;
            }
        }

        return null;
    }

    public boolean deleteCourse(int id) {

        return courseList.removeIf(c -> c.getCourseId() == id);
    }

    public List<Course> searchByTitle(String title) {

        List<Course> result = new ArrayList<>();

        for(Course c : courseList) {
            if(c.getTitle().equalsIgnoreCase(title)) {
                result.add(c);
            }
        }

        return result;
    }
}
package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderService {

    @Autowired
    SupplierOrderRepository repository;

    public SupplierOrder addOrder(SupplierOrder order) {
        return repository.save(order);
    }

    public List<SupplierOrder> getAllOrders() {
        return repository.findAll();
    }
}