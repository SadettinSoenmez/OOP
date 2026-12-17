package business;

import static org.junit.jupiter.api.Assertions.*;

import java.util.function.BooleanSupplier;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StadtfuehrungTest {
	
	private Stadtfuehrung stadtfuehrung;

	@BeforeEach
	void setUp() throws Exception {
		this.stadtfuehrung = new Stadtfuehrung("Stadttor", 13, "Gang entlang der Stadtmauer", 16, new String[] {"20270116", "20270117", "20270123"});
	}

	@AfterEach
	void tearDown() throws Exception {
		this.stadtfuehrung = null;
	}

	@Test
	void testConstructor() {
		BooleanSupplier bs = () -> this.stadtfuehrung.getTitel().equals("Stadttor");
		assertTrue(bs.getAsBoolean());
	}
	
	@Test
	void testConstructor2() {
		Throwable exc = assertThrows(IllegalArgumentException.class, () -> { 
			new Stadtfuehrung(null, 13, "Gang entlang der Stadtmauer", 16, new String[] {"20270116", "20270117", "20270123"});
		});
		assertEquals("Der Titel darf nicht leer sein!", exc.getMessage());
	}
}
