package org.example.exercisevalidation_event.Controller;


import jakarta.validation.Valid;
import org.example.exercisevalidation_event.Model.Event;
import org.example.exercisevalidation_event.Response.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v2/event")
public class EventController {

    ArrayList<Event> events = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getEvent(){
        return ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event Added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable String id, @RequestBody @Valid Event event, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i=0;i< events.size();i++){
            if (events.get(i).getID().equalsIgnoreCase(id)){
                events.set(i,event);
                return ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable String id){

        for (int i=0;i< events.size();i++){
            if (events.get(i).getID().equalsIgnoreCase(id)){
                events.remove(i);
                return ResponseEntity.status(200).body(new ApiResponse("Event deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }


    @PutMapping("/change-capacity/{id}")
    public ResponseEntity<?> changeCapacity(@PathVariable String id, @RequestBody @Valid Event newcap, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i=0;i< events.size();i++){
            if (events.get(i).getID().equals(id)){
                events.get(i).setCapacity(newcap.getCapacity());
                return ResponseEntity.status(200).body(new ApiResponse("Event capacity has changed successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }

    @GetMapping("/event-id/{id}")
    public ResponseEntity<?> eventID(@PathVariable String id){

        for (int i=0;i<events.size();i++){
            if (events.get(i).getID().equals(id)){
                return ResponseEntity.status(200).body(events.get(i));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }


}
