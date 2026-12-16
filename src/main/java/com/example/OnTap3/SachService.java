package com.example.OnTap3;

import java.util.ArrayList;
import java.util.List;

public class SachService {
    private List<Sach> dsSach = new ArrayList<>();

    public boolean themSach(Sach sach){
        dsSach.add(sach);
        return true;
    }

    public boolean suaSach(Sach sachMoi) {
        if (sachMoi == null) {
            throw new IllegalArgumentException("Sách không đc để trống");
        }
        if (sachMoi.getNamXuatBan() < 1990 || sachMoi.getNamXuatBan() > 2025) {
            throw new IllegalArgumentException("Năm sản xuất không hợp lệ");
        }
        if (sachMoi.getMaSach() == null || sachMoi.getMaSach().trim().isEmpty() ||
                sachMoi.getTenSach() == null || sachMoi.getTenSach().trim().isEmpty() ||
                sachMoi.getTacGia() == null || sachMoi.getTacGia().trim().isEmpty()
        ) {
            throw new IllegalArgumentException("Các trường không đc để trống");
        }
        for (Sach sach : dsSach) {
            if (sach.getMaSach().equals(sachMoi.getMaSach())) {
                sach.setTenSach(sachMoi.getTenSach());
                sach.setTacGia(sachMoi.getTacGia());
                sach.setGia(sachMoi.getGia());
                return true;
            }
        }
        throw new IllegalArgumentException("Mã không tồn tại");
    }
}
