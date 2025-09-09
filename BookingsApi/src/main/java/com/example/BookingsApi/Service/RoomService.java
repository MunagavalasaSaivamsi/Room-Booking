package com.example.BookingsApi.Service;

import com.example.BookingsApi.Model.Room;
import com.example.BookingsApi.Repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;

    public String addRoom(Room room){
        if(roomRepository.findByName(room.getName())!=null) {
            return "Room with this name already exists!";
        }
        roomRepository.save(room);
        return "Room added successfully!";
    }

    public List<Room> getAllRooms(){
        return roomRepository.findAll();
    }

    public String deleteRoom(Long id){
        roomRepository.deleteById(id);
        return "Room deleted successfully!";
    }
}
