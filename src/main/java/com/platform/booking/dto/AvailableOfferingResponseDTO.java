package com.platform.booking.dto;

import java.util.List;

public class AvailableOfferingResponseDTO {
    private String id;
    private String courseId;
    private String teacherId;
    private String title;
    private int capacity;
    private int bookedCount;
    private List<SessionResponseDTO> sessions;

    public AvailableOfferingResponseDTO(String id, String courseId, String teacherId, String title, int capacity, int bookedCount, List<SessionResponseDTO> sessions) {
        this.id = id;
        this.courseId = courseId;
        this.teacherId = teacherId;
        this.title = title;
        this.capacity = capacity;
        this.bookedCount = bookedCount;
        this.sessions = sessions;
    }

    // 💡 PUBLIC GETTERS REQURED BY JACKSON
    public String getId() { return id; }
    public String getCourseId() { return courseId; }
    public String getTeacherId() { return teacherId; }
    public String getTitle() { return title; }
    public int getCapacity() { return capacity; }
    public int getBookedCount() { return bookedCount; }
    public List<SessionResponseDTO> getSessions() { return sessions; }
}
