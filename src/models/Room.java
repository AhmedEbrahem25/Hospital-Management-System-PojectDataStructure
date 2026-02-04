package models;

import datastructures.*;
import utils.*;

import java.sql.*;
import java.util.ArrayList;

public class Room {
    private int roomNumber;        // Room number (identifier)
    private String roomType;       // Type of room (e.g., ICU, private)
    private boolean unavailable;   // Indicates if the room is unavailable

    // Constructor
    public Room(int roomNumber, String roomType, boolean unavailable) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.unavailable = unavailable;
    }
    public Room( String roomType, boolean unavailable) {
        this.roomType = roomType;
        this.unavailable = unavailable;
    }

    // Method to check if the room already exists by room_number
    public static boolean isRoomExist(Connection conn, int roomNumber) {
        String query = "SELECT room_number FROM rooms WHERE room_number = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, roomNumber);
            ResultSet rs = pstmt.executeQuery();
            return rs.next(); // If a matching record exists, return true
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Method to add a new room to the database with check for existing room
    public static String addRoom(Connection conn, Room room, ArrayList<Room> roomsList) {
        // Check if the room already exists in the database
        if (isRoomExist(conn, room.getRoomNumber())) {
            return "The room with number " + room.getRoomNumber() + " already exists.";
        }

        // SQL query to insert the new room
        String query = "INSERT INTO rooms (room_type, unavailable) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, room.getRoomType());
            if (room.isUnavailable()){
            pstmt.setInt(2, 1);}
            else {
                pstmt.setInt(2, 0);
            }
            pstmt.executeUpdate();
            roomsList.clear();
            roomsList.addAll(Room.getRoomsFromDB(conn));

            return "Room added to the database.";
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while adding room.";
        }
    }


    // Method to retrieve room details by room_number
    public static Room getRoom(ArrayList<Room> roomsList, int roomNumber) {
        for (Room room : roomsList) {
            if (room.getRoomNumber() == roomNumber) {
                return room; // Return the room if found
            }
        }
        return null; // Not found
    }

    // Method to delete a room from the database
    public static String deleteRoom(Connection conn, ArrayList<Room> roomsList, int roomNumber) {
        // Search for the room in the list
        Room roomToDelete = getRoom(roomsList, roomNumber);

        if (roomToDelete == null) {
            return "Room not found in the list."; // Room not found
        }

        // SQL query to delete the room from the database
        String deleteQuery = "DELETE FROM rooms WHERE room_number = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(deleteQuery)) {
            pstmt.setInt(1, roomNumber);
            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                // If the deletion was successful, remove the room from the list
                roomsList.remove(roomToDelete);
                return "Room with room_number " + roomNumber + " deleted from both database and list.";
            } else {
                return "Room not found in the database.";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "Error occurred while deleting room.";
        }
    }

    // Method to get all rooms from the database
    public static ArrayList<Room> getRoomsFromDB(Connection conn) {
        ArrayList<Room> rooms = new ArrayList<>();
        String query = "SELECT room_number, room_type, unavailable FROM rooms";

        try (PreparedStatement pstmt = conn.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int roomNumber = rs.getInt("room_number");
                String roomType = rs.getString("room_type");
                boolean unavailable;
                if (rs.getInt("unavailable")==1){
                      unavailable =true;}
                else  {
                    unavailable=false;
                }

                // Create a new Room object from the result set
                Room room = new Room(roomNumber, roomType, unavailable);
                rooms.add(room); // Add the room to the list
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return rooms;
    }

    // Getters and Setters
    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public boolean isUnavailable() {
        return unavailable;
    }

    public void setUnavailable(boolean unavailable) {
        this.unavailable = unavailable;
    }

    @Override
    public String toString() {
        return "Room [Number: " + roomNumber + ", Type: " + roomType + ", Unavailable: " + unavailable + "]";
    }
}
