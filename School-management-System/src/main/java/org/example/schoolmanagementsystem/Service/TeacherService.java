package org.example.schoolmanagementsystem.Service;

import lombok.AllArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiException;
import org.example.schoolmanagementsystem.Model.Teacher;
import org.example.schoolmanagementsystem.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TeacherService {
    private  final TeacherRepository teacherRepository;


    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public void addTeacher(Teacher teacherClass) {
        teacherRepository.save(teacherClass);
    }

    public void updateTeacher(Integer id, Teacher teacherClass){
        Teacher oldTeacher = teacherRepository.findTeacherById(id);

        if(oldTeacher == null){
            throw new RuntimeException("Teacher not found");
        }
        oldTeacher.setName(teacherClass.getName());
        oldTeacher.setAge(teacherClass.getAge());
        oldTeacher.setEmail(teacherClass.getEmail());
        oldTeacher.setSalary(teacherClass.getSalary());

        teacherRepository.save(oldTeacher);
    }

    public void deleteTeacher(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }

        teacherRepository.delete(teacher);
    }

    public Teacher getTeacherInfo(Integer id) {
        Teacher teacher = teacherRepository.findTeacherById(id);
        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }
        return teacher;
    }
}


