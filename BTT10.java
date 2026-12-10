import java.util.ArrayList;
import java.util.List;
interface IThanhTien {
    double tinhThanhTien();
}

// Yêu cầu 2: Xây dựng lớp trừu tượng Sach hiện thực IThanhTien
abstract class Sach implements IThanhTien {
    protected String maSach;
    protected double donGia;
    protected int soLuong;

    public Sach(String maSach, double donGia, int soLuong) {
        this.maSach = maSach;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public double getDonGia() {
        return donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    @Override
    public abstract double tinhThanhTien();
}

// Lớp SachGiaoKhoa kế thừa Sach
// Quy ước ví dụ: tình trạng "moi" tính 100% đơn giá, tình trạng "cu" giảm 50% đơn giá
class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoặc "cu"

    public SachGiaoKhoa(String maSach, double donGia, int soLuong, String tinhTrang) {
        super(maSach, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    @Override
    public double tinhThanhTien() {
        if ("cu".equalsIgnoreCase(tinhTrang)) {
            return soLuong * donGia * 0.5;
        }
        return soLuong * donGia;
    }
}

// Lớp SachThamKhao kế thừa Sach
// Quy ước ví dụ: cộng thêm thuế (thue được truyền vào, ví dụ 0.05 là 5%)
class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, double donGia, int soLuong, double thue) {
        super(maSach, donGia, soLuong);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return soLuong * donGia * (1 + thue);
    }
}

// Lớp quản lý thư viện
class ThuVien {
    private List<Sach> danhSachSach = new ArrayList<>();

    public void themSach(Sach sach) {
        danhSachSach.add(sach);
    }

    // Yêu cầu 3: Tính tổng tiền của tất cả các cuốn sách trong thư viện
    public double tinhTongTien() {
        double tongTien = 0;
        for (Sach sach : danhSachSach) {
            tongTien += sach.tinhThanhTien();
        }
        return tongTien;
    }
}

// Chương trình kiểm thử
public class BTT10 {
    public static void main(String[] args) {
        ThuVien thuVien = new ThuVien();

        thuVien.themSach(new SachGiaoKhoa("SGK01", 50000, 2, "moi"));

        thuVien.themSach(new SachGiaoKhoa("SGK02", 40000, 3, "cu"));

        thuVien.themSach(new SachThamKhao("STK01", 100000, 2, 0.1));

        System.out.println("Tong tien tat ca sach trong thu vien: " + thuVien.tinhTongTien());
    }

}


