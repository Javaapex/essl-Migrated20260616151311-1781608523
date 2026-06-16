package com.example.project.model;

.example.project.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendanceRecordTest {

    @Mock
    private AttendanceRecord attendanceRecord;

    @BeforeEach
    void setup() {
        attendanceRecord = new AttendanceRecord();
    }

    @Test
    void testGetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertEquals(userId, attendanceRecord.getUserId());
    }

    @Test
    void testSetUserId() {
        String userId = "testUser";
        attendanceRecord.setUserId(userId);
        assertEquals(userId, attendanceRecord.getUserId());
    }

    @Test
    void testGetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertEquals(userName, attendanceRecord.getUserName());
    }

    @Test
    void testSetUserName() {
        String userName = "testName";
        attendanceRecord.setUserName(userName);
        assertEquals(userName, attendanceRecord.getUserName());
    }

    @Test
    void testGetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertEquals(date, attendanceRecord.getDate());
    }

    @Test
    void testSetDate() {
        LocalDate date = LocalDate.now();
        attendanceRecord.setDate(date);
        assertEquals(date, attendanceRecord.getDate());
    }

    @Test
    void testGetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertEquals(inTime, attendanceRecord.getInTime());
    }

    @Test
    void testSetInTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertEquals(inTime, attendanceRecord.getInTime());
    }

    @Test
    void testGetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertEquals(outTime, attendanceRecord.getOutTime());
    }

    @Test
    void testSetOutTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertEquals(outTime, attendanceRecord.getOutTime());
    }

    @Test
    void testGetDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(1).plusMinutes(30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertEquals("1h 30m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.plusHours(1).plusMinutes(30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertEquals("1h 30m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationNullInTime() {
        LocalDateTime outTime = LocalDateTime.now();
        attendanceRecord.setOutTime(outTime);
        assertEquals(null, attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationNullOutTime() {
        LocalDateTime inTime = LocalDateTime.now();
        attendanceRecord.setInTime(inTime);
        assertEquals(null, attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationBothNull() {
        assertEquals(null, attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationNegativeDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime.minusHours(1).minusMinutes(30);
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertEquals("1h 30m", attendanceRecord.getDuration());
    }

    @Test
    void testUpdateDurationZeroDuration() {
        LocalDateTime inTime = LocalDateTime.now();
        LocalDateTime outTime = inTime;
        attendanceRecord.setInTime(inTime);
        attendanceRecord.setOutTime(outTime);
        assertEquals("0h 0m", attendanceRecord.getDuration());
    }
}