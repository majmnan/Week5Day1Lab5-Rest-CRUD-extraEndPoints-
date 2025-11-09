package com.example.projecttrackersystem.Controller;

import Api.ApiResponse;
import com.example.projecttrackersystem.Model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Project> getProjects(){
        return projects;
    }

    @PostMapping("/add")
    public ApiResponse addProject(@RequestBody Project project){
        projects.add(project);
        return new ApiResponse("Student added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateProject(@PathVariable int index, @RequestBody Project project){
        projects.set(index, project);
        return new ApiResponse("Project updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteProject(@PathVariable int index){
        projects.remove(index);
        return new ApiResponse("Project deleted successfully");
    }

    @PutMapping("/make-done/{index}")
    public ApiResponse makeDone(@PathVariable int index){
        projects.get(index).setDone("Done");
        return new ApiResponse("Project status changed to done successfully");
    }

    @GetMapping("get-title/{title}")
    public Project getByTitle(@PathVariable String title){
        for(Project p : projects){
            if(p.getTitle().equalsIgnoreCase(title))
                return p;
        }
        return null;
    }

    @GetMapping("get-company/{companyName}")
    public ArrayList<Project> getCompanyProjects(@PathVariable String companyName){
        ArrayList<Project> companyProjects = new ArrayList<>();

        for(Project p : projects){
            if(p.getCompanyName().equalsIgnoreCase(companyName))
                companyProjects.add(p);
        }

        return companyProjects;
    }



}
