package com.example.konwerter;

import junit.framework.TestCase;

import org.junit.Test;

public class CalculatorTest extends TestCase {
    @Test
    public void testKonwertujNaDziesietny_JezeliZDwojkowego(){
        assertEquals(22,Calculator.konwertujNaDziesietny(2, "10110"));
    }
    @Test
    public void testKonwertujNaDziesietny_JezeliZDziesietnego(){
        assertEquals(25, Calculator.konwertujNaDziesietny(10, "25"));
    }
    @Test
    public void testKonwertujNaDziesietny_JezeliZSzesnastkowego(){
        assertEquals(162,Calculator.konwertujNaDziesietny(16, "A2"));
    }
    @Test
    public void testKonwertujZDziesietnego_JezeliNaDwojkowy(){
        assertEquals("10110", Calculator.konwertujZDziesietnego(2, 22));
    }
    @Test
    public void testKonwertujZDziesietnego_JezeliNaDziesietny(){
        assertEquals("25", Calculator.konwertujZDziesietnego(10, 25));
    }
    @Test
    public void testKonwertujZDziesietnego_JezeliNaSzesnastkowy(){
        assertEquals("A2", Calculator.konwertujZDziesietnego(16, 162));
    }

}