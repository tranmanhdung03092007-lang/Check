package com.example.OnTap3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServiceTest {
    private SachService sachService;
    @BeforeEach
    void setUp(){
        sachService = new SachService();
        sachService.themSach(new Sach("S01","A","B",1990,20000));
    }

    @Test
    public void HL1990(){
        Sach sach = new Sach("S01","A","B",1990,20000);
    }

    @Test
    public void HL1991(){
        Sach sach = new Sach("S01","A","B",1991,20000);
    }

    @Test
    public void HL2025(){
        Sach sach = new Sach("S01","A","B",2025,20000);
    }

    @Test
    public void HL2024(){
        Sach sach = new Sach("S01","A","B",2024,20000);
    }

    @Test
    public void KHL2026(){
        Sach sach = new Sach("S01","A","B",2026,20000);
        assertThrows(IllegalArgumentException.class,()->sachService.suaSach(sach));
    }

    @Test
    public void KHL_maTrong(){
        Sach sach = new Sach("","A","B",1990,20000);
        assertThrows(IllegalArgumentException.class,()->sachService.suaSach(sach));
    }

    @Test
    public void KHL_tenTrong(){
        Sach sach = new Sach("S01","","B",1990,20000);
        assertThrows(IllegalArgumentException.class,()->sachService.suaSach(sach));
    }

    @Test
    public void KHL_TGTrong(){
        Sach sach = new Sach("S01","A","",1990,20000);
        assertThrows(IllegalArgumentException.class,()->sachService.suaSach(sach));
    }
}