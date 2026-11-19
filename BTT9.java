import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class NgayNhap {
    private int ngay;
    private int thang;
    private int nam;

    public NgayNhap(int ngay, int thang, int nam) {
        this.ngay = ngay;
        this.thang = thang;
        this.nam = nam;
    }

    @Override
    public String toString() {
        return String.format("%02d/%02d/%04d", ngay, thang, nam);
    }
}

abstract class Sach {
    protected String maSach;
    protected NgayNhap ngayNhap;
    protected double donGia;
    protected int soLuong;
    protected String nhaXuatBan;

    public Sach(String maSach, NgayNhap ngayNhap, double donGia, int soLuong, String nhaXuatBan) {
        this.maSach = maSach;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nhaXuatBan = nhaXuatBan;
    }

    public abstract double tinhThanhTien();

    public double getDonGia() {
        return donGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    @Override
    public String toString() {
        return String.format(
                "ma: %s | ngay nhap: %s | don gia: %,.0f | sl: %d | nxb: %s | thanh tien: %,.0f",
                maSach, ngayNhap, donGia, soLuong, nhaXuatBan, tinhThanhTien()
        );
    }
}

class SachGiaoKhoa extends Sach {
    private String tinhTrang; // "moi" hoac "cu"

    public SachGiaoKhoa(String maSach, NgayNhap ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, String tinhTrang) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.tinhTrang = tinhTrang.trim();
    }

    @Override
    public double tinhThanhTien() {
        double tienGoc = soLuong * donGia;
        if (tinhTrang.equalsIgnoreCase("cu") || tinhTrang.equalsIgnoreCase("cũ")) {
            return tienGoc * 0.5;
        }
        return tienGoc;
    }

    @Override
    public String toString() {
        String trangThaiHienThi = (tinhTrang.equalsIgnoreCase("cu") || tinhTrang.equalsIgnoreCase("cũ"))
                ? "cu" : "moi";
        return "[sgk - " + trangThaiHienThi + "] " + super.toString();
    }
}

class SachThamKhao extends Sach {
    private double thue;

    public SachThamKhao(String maSach, NgayNhap ngayNhap, double donGia, int soLuong,
                        String nhaXuatBan, double thue) {
        super(maSach, ngayNhap, donGia, soLuong, nhaXuatBan);
        this.thue = thue;
    }

    @Override
    public double tinhThanhTien() {
        return (soLuong * donGia) + thue;
    }

    @Override
    public String toString() {
        return String.format("[stk - thue: %,.0f] %s", thue, super.toString());
    }
}

class QuanLyThuVien {
    private final List<Sach> danhSachSach = new ArrayList<>();

    public void themSach(Sach sach) {
        danhSachSach.add(sach);
    }

    public void nhapDanhSach(Scanner sc) {
        System.out.print("nhap so luong sach can them: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- nhap thong tin sach thu " + (i + 1) + " ---");
            System.out.print("chon loai sach (1: sach giao khoa, 2: sach tham khao): ");
            int loai = Integer.parseInt(sc.nextLine().trim());

            System.out.print("ma sach: ");
            String maSach = sc.nextLine().trim();

            System.out.print("ngay nhap: ");
            int ngay = Integer.parseInt(sc.nextLine().trim());

            System.out.print("thang nhap: ");
            int thang = Integer.parseInt(sc.nextLine().trim());

            System.out.print("nam nhap: ");
            int nam = Integer.parseInt(sc.nextLine().trim());

            System.out.print("don gia: ");
            double donGia = Double.parseDouble(sc.nextLine().trim());

            System.out.print("so luong: ");
            int soLuong = Integer.parseInt(sc.nextLine().trim());

            System.out.print("nha xuat ban: ");
            String nxb = sc.nextLine().trim();

            NgayNhap ngayNhap = new NgayNhap(ngay, thang, nam);

            if (loai == 1) {
                System.out.print("tinh trang (moi/cu): ");
                String tinhTrang = sc.nextLine().trim();
                themSach(new SachGiaoKhoa(maSach, ngayNhap, donGia, soLuong, nxb, tinhTrang));
            } else if (loai == 2) {
                System.out.print("thue: ");
                double thue = Double.parseDouble(sc.nextLine().trim());
                themSach(new SachThamKhao(maSach, ngayNhap, donGia, soLuong, nxb, thue));
            } else {
                System.out.println("loai sach khong hop le! vui long nhap lai cuon nay.");
                i--;
            }
        }
    }

    public void xuatDanhSach() {
        System.out.println("\n=== danh sach cac loai sach ===");
        if (danhSachSach.isEmpty()) {
            System.out.println("danh sach trong.");
            return;
        }
        for (Sach s : danhSachSach) {
            System.out.println(s);
        }
    }

    public double tinhTongThanhTienSGK() {
        double tong = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongThanhTienSTK() {
        double tong = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSachSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        return dem == 0 ? 0 : tongDonGia / dem;
    }

    public void xuatSGKTheoNXB(String tenNXB) {
        String key = tenNXB.trim().toLowerCase();
        System.out.println("\n=== sach giao khoa cua nxb '" + tenNXB.trim().toLowerCase() + "' ===");
        boolean timThay = false;
        for (Sach s : danhSachSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan().trim().toLowerCase().equals(key)) {
                System.out.println(s);
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("khong co sach giao khoa nao cua nha xuat ban nay.");
        }
    }
}

public class BTT9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLyThuVien ql = new QuanLyThuVien();
        // nhap danh sach tu ban phim
        ql.nhapDanhSach(sc);

        // xuat danh sach
        ql.xuatDanhSach();

        // tinh tong thanh tien tung loai
        System.out.println("\n=== tong thanh tien tung loai ===");
        System.out.printf("tong thanh tien sach giao khoa: %,.0f%n", ql.tinhTongThanhTienSGK());
        System.out.printf("tong thanh tien sach tham khao: %,.0f%n", ql.tinhTongThanhTienSTK());

        // tinh trung binh cong don gia sach tham khao
        System.out.println("\n=== trung binh cong don gia sach tham khao ===");
        System.out.printf("trung binh cong don gia stk: %,.2f%n", ql.tinhTrungBinhDonGiaSTK());

        // xuat cac sach giao khoa cua nxb x
        System.out.print("\nnhap ten nha xuat ban x can tim sach giao khoa: ");
        String nxbX = sc.nextLine();
        ql.xuatSGKTheoNXB(nxbX);

        sc.close();
    }
}
