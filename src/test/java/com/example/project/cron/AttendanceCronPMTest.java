package com.example.project.cron;

.example.project.cron;

import com.example.project.controller.AttendanceController;
import com.example.project.service.WeeklyAttendanceReportService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AttendanceCronPMTest {

    @Mock
    private WeeklyAttendanceReportService weeklyReportService;

    @Mock
    private AttendanceController attendanceController;

    @InjectMocks
    private AttendanceCronPM attendanceCronPM;

    @BeforeEach
    void setup() {
        attendanceCronPM = new AttendanceCronPM(weeklyReportService, attendanceController);
    }

    @Test
    void sendDailyEmail_NoArgs() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendDailyEmail();

        // Assert
        verify(attendanceController, times(1)).sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString());
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    void sendDailyEmail_ThrowsException() {
        // Arrange
        when(attendanceController.sendAttendanceEmailHtml(anyString(), anyString(), anyString(), anyString())).thenThrow(new RuntimeException("Test exception"));

        // Act and Assert
        assertThrows(RuntimeException.class, attendanceCronPM::sendDailyEmail);
    }

    @Test
    void sendWeeklyEmail_ValidDates() {
        // Arrange
        LocalDate today = LocalDate.now();
        LocalDate currentMonday = today.minusDays(today.getDayOfWeek().getValue() - 1);
        LocalDate previousMonday = currentMonday.minusWeeks(1);
        when(weeklyReportService.getWeekStartMonday(any())).thenReturn(currentMonday);
        when(attendanceController.sendWeeklyAttendanceEmailHtml(anyString(), anyString())).thenReturn("Email sent");

        // Act
        attendanceCronPM.sendWeeklyEmail();

        // Assert
        verify(weeklyReportService, times(1)).getWeekStartMonday(today);
        verify(attendanceController, times(1)).sendWeeklyAttendanceEmailHtml(previousMonday.toString(), "Cron");
        verifyNoMoreInteractions(attendanceController);
    }

    @Test
    void sendWeeklyEmail_ThrowsException() {
        // Arrange
        when(weeklyReportService.getWeekStartMonday(any())).thenThrow(new RuntimeException("Test exception"));

        // Act and Assert
        assertThrows(RuntimeException.class, attendanceCronPM::sendWeeklyEmail);
    }
}