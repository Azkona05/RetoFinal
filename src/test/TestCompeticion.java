package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;
import org.junit.After;
import org.junit.Before;

import modelo.Competicion;

public class TestCompeticion {
	Competicion comp;
	@Before
	public void setUp() throws Exception {
		comp = new Competicion ("AME", "AMERICANA");
	}
	
	@Test
	public void testCompeticion() {
		Competicion compe;
		compe= new Competicion ();
		assertNull(compe.getCod_comp());
		assertNull(compe.getNombre_competicion());
	}
	
	@Test
	public void testCompeticionParametros() {
		assertEquals("AME",comp.getCod_comp());
		assertEquals("AMERICANA",comp.getNombre_competicion());
	}
	
	@Test
	public void testGetCodCompeticion() {
		assertEquals("AME", comp.getCod_comp());
	}
	
	@Test
	public void testSetCodCompeticion() {
		comp.setCod_comp("ABC");
		assertEquals("ABC", comp.getCod_comp());
	}
	
	@Test
	public void testGetNombreCompeticion() {
		assertEquals("AMERICANA",comp.getNombre_competicion());
	}
	
	@Test
	public void testSetNombreCompeticion() {
		comp.setNombre_competicion("NACIONAL");
		assertEquals("NACIONAL",comp.getNombre_competicion());
	}
	
	@Test
	public void testToString() {
		String compet;
		compet = comp.toString();
		assertEquals("AMERICANA",comp.toString());
	}
	
	@After
	public void tearDown() throws Exception {
		comp = null;
	}

	

}
