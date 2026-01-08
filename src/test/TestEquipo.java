package test;


import static org.junit.Assert.assertEquals;

import org.junit.Test;
import org.junit.After;
import org.junit.Before;

import modelo.Equipo;

public class TestEquipo {

	Equipo equi;
	@Before
	public void setUp() throws Exception {
		equi = new Equipo ();
		equi.setCod_equi("PAT");
		equi.setNombre_equipo("PATRIOTS");
	}

	@Test
	public void testGetCodEquipo() {
		assertEquals("PAT", equi.getCod_equi());
	}
	
	@Test
	public void testSetCodEquipo() {
		equi.setCod_equi("JET");
		assertEquals("JET", equi.getCod_equi());
	}
	
	@Test
	public void testGetNombreEquipo() {
		assertEquals("PATRIOTS",equi.getNombre_equipo());
	}
	
	@Test
	public void testSetNombreEquipo() {
		equi.setNombre_equipo("JETS");
		assertEquals("JETS",equi.getNombre_equipo());
	}
	
	@Test
	public void testToString() {
		String equip;
		equip = equi.toString();
		assertEquals("PATRIOTS",equi.toString());
	}
	
	@After
	public void tearDown() throws Exception {
		equi=null;
	}
	

	

}
