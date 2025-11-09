package com.example.studentssystem.Controllers;

import Api.ApiResponse;
import com.example.studentssystem.Models.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    ArrayList<Student> students = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Student> getStudents(){
        return students;
    }

    @PostMapping("/add")
    public ApiResponse addStudent(@RequestBody Student student){
        students.add(student);
        return new ApiResponse("Student added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateStudent(@PathVariable int index, @RequestBody Student student){
        students.set(index,student);
        return new ApiResponse("Student updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteStudent(@PathVariable int index){
        students.remove(index);
        return new ApiResponse("Student deleted successfully");
    }

    @GetMapping("/get-honor-id/{id}")
    public ApiResponse getHonorCategory(@PathVariable String id){
        for(Student s : students){
            if(s.getId().equals(id)){
                if(s.getGpa() >= 4.75)
                    return new ApiResponse("Excellent with first honors");
                else if(s.getGpa() >= 4.5)
                    return new ApiResponse("Excellent with second honors");
                else if(s.getGpa() >= 4.25)
                    return new ApiResponse("Very good with second honors");
                else {
                    return new ApiResponse("No honors");
                }
            }
        }
        return new ApiResponse("there is no student with this id!");
    }

    @GetMapping("/get/gt-avg")
    public ArrayList<Student> getGreaterThanAvg(){
        double sum = 0;
        for(Student s : students){
            sum += s.getGpa();
        }
        double avgGpa = sum/students.size();

        ArrayList<Student> studentsGTAvg = new ArrayList<>();
        for(Student s : students){
            if(s.getGpa() > avgGpa){
                studentsGTAvg.add(s);
            }
        }
        return studentsGTAvg;
    }


}
