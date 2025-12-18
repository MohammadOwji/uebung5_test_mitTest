package Test.Trikot;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import business.trikots.Trikot;

class TrikotTest {
	private Trikot trikot;


	@AfterEach
	void tearDown() throws Exception {
		this.trikot = null;
	}

	@Test
	void testTrikot() {
		this.trikot = new Trikot(1, 2, 25.5, 20240701);
		assertTrue(() -> this.trikot.getTrikotnummer() == 1, "Die Trikotnummer wurde nicht richtig gesetzt");
		assertTrue(()->this.trikot.getGroesse() == 2, ()-> "Die Größe wurde nicht richtig gesetzt");
	
		Throwable exc = assertThrows(IllegalArgumentException.class, () -> {new Trikot(-1, 40, 29.99, 20201101);});
		assertEquals("Die Trikotnummer darf nicht 0 oder negativ sein.", exc.getMessage());
	}

}
