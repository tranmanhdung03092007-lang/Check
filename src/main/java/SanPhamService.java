import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> dsSanPham = new ArrayList<>();

    public boolean themSp(SanPham sp){
        //kiem tra doi tuong null
        if (sp == null){
            throw new IllegalArgumentException("Doi tuong san pham k duoc null");
        }
        //kiem tra ma trong
        if (sp.getMa() == null || sp.getMa().trim().isEmpty()){
            throw new IllegalArgumentException("ma sp k duoc de trong");
        }
        //kiem tr so luong: 1 den 200
        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 200){
            throw new IllegalArgumentException("So luong nam trong khoang 1 den 200");
        }
        //validate: ma ton tai
        for (SanPham item : dsSanPham){
            if (item.getMa().equals(sp.getMa())){
                throw new IllegalArgumentException("ma da ton tai; "+ sp.getMa());
            }
        }
        dsSanPham.add(sp);
        return true;
    }
}
