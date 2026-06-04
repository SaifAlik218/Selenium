package com.calci.app;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class testCalci {

	@Test
	void testAdd()
	{
		int res=Runner.add(10, 10);
		assertEquals(20, res);
		assertEquals(20,Runner.add(10, 10));
		assertEquals(30, Runner.add(15, 15));
	}
	@Test
	void testCheck()
	{
		assertTrue(Runner.check(10));
		assertTrue(Runner.check(15));
		assertFalse(Runner.check(11));
	}
	@Test
	void testNull()
	{
		Runner run=null;
		assertNull(run);
		Runner running = new Runner();
		assertNotNull(running);
	}
}
