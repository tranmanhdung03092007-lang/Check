package com.example.OnTap3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KtraSDTest {
    private KtraSD ktra;
    @BeforeEach
    void setUp(){
        ktra = new KtraSD();
    }
    @Test
    public void HL1(){
        assertTrue(ktra.ktraSD(1));
    }

    @Test
    public void HL2(){
        assertTrue(ktra.ktraSD(2));
    }

    @Test
    public void HL99(){
        assertTrue(ktra.ktraSD(9));
    }

    @Test
    public void HL100(){
        assertTrue(ktra.ktraSD(100));
    }

    @Test
    public void KHL101(){
        assertThrows(IllegalArgumentException.class,()->ktra.ktraSD(101));
    }
}