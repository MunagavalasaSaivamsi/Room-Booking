package com.example.BookingsApi.Controller;

import com.example.BookingsApi.Model.Room;
import com.example.BookingsApi.Service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {
    private final RoomService roomService;

    @PostMapping("/add")
    public String addRoom(@RequestBody Room room){
        return roomService.addRoom(room);
    }
    @GetMapping("/all")
    public List<Room> getAllRooms(){
        return roomService.getAllRooms();
    }
    @DeleteMapping("/{id}")
    public String deleteRoom(@PathVariable Long id){
        return roomService.deleteRoom(id);
    }

}
