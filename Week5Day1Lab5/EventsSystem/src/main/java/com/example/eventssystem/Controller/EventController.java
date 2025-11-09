package com.example.eventssystem.Controller;

import ApiResponse.ApiResponse;
import com.example.eventssystem.Model.Event;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/events")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ArrayList<Event> getEvents(){
        return events;
    }

    @PostMapping("/add")
    public ApiResponse addEvent(@RequestBody Event event){
        event.setStartDate(LocalDateTime.now());
        events.add(event);
        return new ApiResponse("Event added successfully");
    }

    @PutMapping("/update/{index}")
    public ApiResponse updateEvent(@PathVariable int index, @RequestBody Event event){
        events.set(index,event);
        return new ApiResponse("Event updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteEvent(@PathVariable int index){
        events.remove(index);
        return new ApiResponse("Event deleted successfully");
    }

    @PutMapping("/update/{index}/capacity/{newCapacity}")
    public ApiResponse updateCapacity(@PathVariable int index, @PathVariable int newCapacity){
        events.get(index).setCapacity(newCapacity);
        return new ApiResponse("Capacity updated successfully");
    }

    @GetMapping("/get-id/{id}")
    public Event getByID(@PathVariable String id){
        for(Event e : events){
            if(e.getId().equals(id))
                return e;
        }
        return null;
    }



}

