package com.example.project.model;

.example.project.model;

import com.example.project.model.AttendanceSoapData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceSoapDataTest {

    @Mock
    private DateTimeFormatter formatter;

    @InjectMocks
    private AttendanceSoapData attendanceSoapData;

    @BeforeEach
    void setup() {
        attendanceSoapData = new AttendanceSoapData();
    }

    @Test
    void testGetUserId() {
        String expectedUserId = "testUser";
        attendanceSoapData.setUserId(expectedUserId);
        assertThat(attendanceSoapData.getUserId()).isEqualTo(expectedUserId);
    }

    @Test
    void testGetUserName() {
        String expectedUserName = "testUser";
        attendanceSoapData.setUserName(expectedUserName);
        assertThat(attendanceSoapData.getUserName()).isEqualTo(expectedUserName);
    }

    @Test
    void testGetTimeStamp() {
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        assertThat(attendanceSoapData.getTimeStamp()).isEqualTo(expectedTimeStamp);
    }

    @Test
    void testGetDirection() {
        String expectedDirection = "testDirection";
        attendanceSoapData.setDirection(expectedDirection);
        assertThat(attendanceSoapData.getDirection()).isEqualTo(expectedDirection);
    }

    @Test
    void testGetTimeAsDateTime() {
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        LocalDateTime expectedDateTime = LocalDateTime.parse(expectedTimeStamp);
        assertThat(attendanceSoapData.getTimeAsDateTime()).isEqualTo(expectedDateTime);
    }

    @Test
    void testGetTimeAsDateTime_NullTimeStamp() {
        attendanceSoapData.setTimeStamp(null);
        assertThrows(NullPointerException.class, attendanceSoapData::getTimeAsDateTime);
    }

    @Test
    void testGetTimeOnly() {
        String expectedTimeStamp = "2025-11-25T10:41:50";
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        LocalDateTime dt = LocalDateTime.parse(expectedTimeStamp);
        String expectedTimeOnly = dt.format(DateTimeFormatter.ofPattern("HH:mm"));
        assertThat(attendanceSoapData.getTimeOnly()).isEqualTo(expectedTimeOnly);
    }

    @Test
    void testGetTimeOnly_NullTimeStamp() {
        attendanceSoapData.setTimeStamp(null);
        assertThrows(NullPointerException.class, attendanceSoapData::getTimeOnly);
    }

    @Test
    void testToString() {
        String expectedUserId = "testUser";
        String expectedTimeStamp = "2025-11-25T10:41:50";
        String expectedDirection = "testDirection";
        attendanceSoapData.setUserId(expectedUserId);
        attendanceSoapData.setTimeStamp(expectedTimeStamp);
        attendanceSoapData.setDirection(expectedDirection);
        String expectedString = expectedUserId + " | " + expectedTimeStamp + " | " + expectedDirection;
        assertThat(attendanceSoapData.toString()).isEqualTo(expectedString);
    }
}