package org.example.schoolmanagementsystem.Service;

import lombok.RequiredArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiException;
import org.example.schoolmanagementsystem.DTO.TeacherDTO;
import org.example.schoolmanagementsystem.Model.Course;
import org.example.schoolmanagementsystem.Model.Teacher;
import org.example.schoolmanagementsystem.Repository.CourseRepository;
import org.example.schoolmanagementsystem.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;


    public List<Course> getAllCourse(){
        return courseRepository.findAll();
    }


    public  void addCourse(Course course){
        courseRepository.save(course);

    }




    public void assignedTeacherToCourse(Integer teacher_id,Integer course_id){
        Teacher teacher =teacherRepository.findTeacherById(teacher_id);
        Course course = courseRepository.findCourseById(course_id);
        if(teacher==null || course==null ){
            throw new ApiException("teacher or course not found");
        }

        course.setTeacher(teacher);
        courseRepository.save(course);
    }

    public void  updateCourse(Integer course_id, Course course){
        Course course1 = courseRepository.findCourseById(course_id);
        if(course1==null){
            throw  new ApiException("Course not found");
        }
        course1.setName(course.getName());

    }

    public  void  deleteCourse(Integer course_id){
        Course course =courseRepository.findCourseById(course_id);
        if(course==null){
            throw new ApiException("course  not found");
        }

        courseRepository.delete(course);
    }





public TeacherDTO getTeacherCourse(Integer course_id){
        Course course = courseRepository.findCourseById(course_id);
        if(course==null){
            throw  new ApiException("not found");
        }
        return  new TeacherDTO(course.getTeacher().getName());
}

}
