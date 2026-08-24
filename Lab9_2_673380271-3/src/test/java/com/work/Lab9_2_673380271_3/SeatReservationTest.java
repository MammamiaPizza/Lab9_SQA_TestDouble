package com.work.Lab9_2_673380271_3;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class SeatReservationTest {
    @Test
    void testSeatIsAvailable() throws SQLException {
        SeatDAO mockDao = mock(SeatDAO.class);
        List<String> fakeSeats = Arrays.asList("A1", "A2", "B1");
        when(mockDao.fetchAvailableSeats()).thenReturn(fakeSeats);
        
        SeatReservation reservation = new SeatReservation(mockDao);
        boolean result = reservation.checkSeatAvailability("A1");
        
        assertTrue(result);
    }
}