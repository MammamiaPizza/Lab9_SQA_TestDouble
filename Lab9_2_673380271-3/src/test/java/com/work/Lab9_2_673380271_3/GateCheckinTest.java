package com.work.Lab9_2_673380271_3;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;


import org.junit.jupiter.api.Test;

class GateCheckinTest {

	@Test
	void test() {
		TicketCounter Mock = mock(TicketCounter.class);
		GateCheckin TestObj = new GateCheckin(Mock);
		
		TestObj.customerEntry(36);
		TestObj.customerEntry(48);
		TestObj.customerEntry(36);
		
		assertTrue(TestObj.getPassengersOnBoard().contains(36));
		assertEquals(2, TestObj.getPassengersOnBoard().size());
		
		assertFalse(TestObj.customerIsEligible(36));
		
		
    }

}
