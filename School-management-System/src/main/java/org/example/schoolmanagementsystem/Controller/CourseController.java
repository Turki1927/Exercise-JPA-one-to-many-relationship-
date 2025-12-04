package org.example.schoolmanagementsystem.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiResponse;
import org.example.schoolmanagementsystem.Model.Course;
import org.example.schoolmanagementsystem.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/course")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;

    @GetMapping("/get")
    public ResponseEntity getAllCourses(){
        return ResponseEntity.status(200).body(courseService.getAllCourse());
    }

    @PostMapping("/add")
    public  ResponseEntity addCourse(@Valid @RequestBody Course course){
        courseService.addCourse(course);
        return ResponseEntity.status(200).body(new ApiResponse("Course added Successfully"));

    }

    @PutMapping("/assign/{teacher_id}/{course_id}")
    public  ResponseEntity assignCourseToTeacher(@PathVariable Integer teacher_id , @PathVariable Integer course_id){
        courseService.assignedTeacherToCourse(teacher_id,course_id);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher is assigned to Course Successfully"));
    }

    @PutMapping("/update/{course_id}")
    public ResponseEntity updateCourse(@PathVariable Integer course_id ,@RequestBody @Valid Course course){
        courseService.updateCourse(course_id,course);
        return ResponseEntity.status(200).body(new ApiResponse("Course has been update Successfully"));
    }


    @DeleteMapping("/deleted/{course_id}")
    public ResponseEntity  deleteCourse(@PathVariable Integer course_id){
        courseService.deleteCourse(course_id);
        return ResponseEntity.status(200).body(new ApiResponse("Course deleted Successfully"));
    }

    @GetMapping("get-teacher/{course_id}")
    public ResponseEntity getTeacherCourse(@PathVariable Integer course_id){

        return ResponseEntity.status(200).body((courseService.getTeacherCourse(course_id)));
    }

}
