import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;


interface IThanhtien {
    double tinhThanhTien();
}

abstract class Sach implements IThanhtien, Serializable {
    private static final long serialVersionUID = 1L;

    protected String maSach;
    protected String tenSach;
    protected String nhaXuatBan;
    protected String ngayNhap;
    protected double donGia;
    protected int soLuong;

    public Sach() {
    }

    public Sach(String maSach, String tenSach, String nhaXuatBan, String ngayNhap, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.nhaXuatBan = nhaXuatBan;
        this.ngayNhap = ngayNhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSach() {
        return maSach;
    }

    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public String getNgayNhap() {
        return ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public abstract void nhapThongTin(Scanner sc);

    protected void nhapThongTinChung(Scanner sc) {
        System.out.print("Nhập tên sách: ");
        this.tenSach = sc.nextLine();
        System.out.print("Nhập nhà xuất bản: ");
        this.nhaXuatBan = sc.nextLine();
        System.out.print("Nhập ngày nhập (dd/mm/yyyy): ");
        this.ngayNhap = sc.nextLine();
        System.out.print("Nhập đơn giá: ");
        this.donGia = Double.parseDouble(sc.nextLine());
        System.out.print("Nhập số lượng: ");
        this.soLuong = Integer.parseInt(sc.nextLine());
    }

    public void hienThiThongTin() {
        System.out.printf("Mã sách: %-8s | Tên: %-20s | NXB: %-15s | Ngày nhập: %-10s | Đơn giá: %10.2f | SL: %-4d",
                maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
    }
}

class SachGiaoKhoa extends Sach {
    private static final long serialVersionUID = 1L;
    private String tinhTrang;

    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.tinhTrang = tinhTrang;
    }

    public String getTinhTrang() {
        return tinhTrang;
    }

    public void setTinhTrang(String tinhTrang) {
        this.tinhTrang = tinhTrang;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhập mã sách giáo khoa: ");
        this.maSach = sc.nextLine();
        super.nhapThongTinChung(sc);
        while (true) {
            System.out.print("Nhập tình trạng (Mới/Cũ): ");
            this.tinhTrang = sc.nextLine().trim();
            if (this.tinhTrang.equalsIgnoreCase("Mới") || this.tinhTrang.equalsIgnoreCase("Moi")
                    || this.tinhTrang.equalsIgnoreCase("Cũ") || this.tinhTrang.equalsIgnoreCase("Cu")) {
                this.tinhTrang = (this.tinhTrang.equalsIgnoreCase("Mới") || this.tinhTrang.equalsIgnoreCase("Moi")) ? "Mới" : "Cũ";
                break;
            }
            System.out.println("Tình trạng chỉ được nhập 'Mới' hoặc 'Cũ'. Vui lòng nhập lại!");
        }
    }

    @Override
    public double tinhThanhTien() {
        if (this.tinhTrang != null && this.tinhTrang.equalsIgnoreCase("Mới")) {
            return this.soLuong * this.donGia;
        }
        return this.soLuong * this.donGia * 0.5;
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("[SGK] ");
        super.hienThiThongTin();
        System.out.printf(" | Tình trạng: %-4s | Thành tiền: %12.2f\n", tinhTrang, tinhThanhTien());
    }
}

class SachThamKhao extends Sach {
    private static final long serialVersionUID = 1L;
    private double thue;

    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String nhaXuatBan, String ngayNhap,
                        double donGia, int soLuong, double thue) {
        super(maSach, tenSach, nhaXuatBan, ngayNhap, donGia, soLuong);
        this.thue = thue;
    }

    public double getThue() {
        return thue;
    }

    public void setThue(double thue) {
        this.thue = thue;
    }

    @Override
    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhập mã sách tham khảo: ");
        this.maSach = sc.nextLine();
        super.nhapThongTinChung(sc);
        System.out.print("Nhập tiền thuế: ");
        this.thue = Double.parseDouble(sc.nextLine());
    }

    @Override
    public double tinhThanhTien() {
        return this.soLuong * this.donGia + this.thue;
    }

    @Override
    public void hienThiThongTin() {
        System.out.print("[STK] ");
        super.hienThiThongTin();
        System.out.printf(" | Thuế: %10.2f | Thành tiền: %12.2f\n", thue, tinhThanhTien());
    }
}

class DSSach {
    private ArrayList<Sach> danhSach;

    public DSSach() {
        this.danhSach = new ArrayList<>();
    }

    public boolean themSach(Sach s) {
        if (timKiemTheoMa(s.getMaSach()) != null) {
            System.out.println("Lỗi: Mã sách '" + s.getMaSach() + "' đã tồn tại!");
            return false;
        }
        danhSach.add(s);
        System.out.println("Thêm sách thành công!");
        return true;
    }

    public void hienThiDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sách sách hiện đang trống!");
            return;
        }
        System.out.println("================================================== DANH SÁCH SÁCH ==================================================");
        for (Sach s : danhSach) {
            s.hienThiThongTin();
        }
        System.out.println("====================================================================================================================");
    }

    public Sach timKiemTheoMa(String maSach) {
        for (Sach s : danhSach) {
            if (s.getMaSach().equalsIgnoreCase(maSach.trim())) {
                return s;
            }
        }
        return null;
    }

    public boolean xoaSach(String maSach) {
        Sach s = timKiemTheoMa(maSach);
        if (s != null) {
            danhSach.remove(s);
            System.out.println("Đã xóa sách có mã: " + maSach);
            return true;
        }
        System.out.println("Không tìm thấy sách có mã: " + maSach);
        return false;
    }

    public boolean capNhatSach(String maSach, Scanner sc) {
        Sach s = timKiemTheoMa(maSach);
        if (s == null) {
            System.out.println("Không tìm thấy sách có mã: " + maSach);
            return false;
        }
        System.out.println("Nhập thông tin mới cho sách có mã '" + s.getMaSach() + "':");
        s.nhapThongTinChung(sc);
        if (s instanceof SachGiaoKhoa) {
            SachGiaoKhoa sgk = (SachGiaoKhoa) s;
            while (true) {
                System.out.print("Nhập tình trạng mới (Mới/Cũ): ");
                String tt = sc.nextLine().trim();
                if (tt.equalsIgnoreCase("Mới") || tt.equalsIgnoreCase("Moi")
                        || tt.equalsIgnoreCase("Cũ") || tt.equalsIgnoreCase("Cu")) {
                    sgk.setTinhTrang((tt.equalsIgnoreCase("Mới") || tt.equalsIgnoreCase("Moi")) ? "Mới" : "Cũ");
                    break;
                }
                System.out.println("Tình trạng không hợp lệ, vui lòng nhập lại!");
            }
        } else if (s instanceof SachThamKhao) {
            SachThamKhao stk = (SachThamKhao) s;
            System.out.print("Nhập tiền thuế mới: ");
            stk.setThue(Double.parseDouble(sc.nextLine()));
        }
        System.out.println("Cập nhật thông tin thành công!");
        return true;
    }

    public double tinhTongThanhTien() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void thongKeSoLuong() {
        int soDauSachGK = 0, tongSLGK = 0;
        int soDauSachTK = 0, tongSLTK = 0;

        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                soDauSachGK++;
                tongSLGK += s.getSoLuong();
            } else if (s instanceof SachThamKhao) {
                soDauSachTK++;
                tongSLTK += s.getSoLuong();
            }
        }
        System.out.println("--- THỐNG KÊ SỐ LƯỢNG SÁCH ---");
        System.out.println("Sách giáo khoa : " + soDauSachGK + " đầu sách (Tổng số lượng: " + tongSLGK + " cuốn)");
        System.out.println("Sách tham khảo : " + soDauSachTK + " đầu sách (Tổng số lượng: " + tongSLTK + " cuốn)");
    }

    public void ghiFile(String tenFile) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(tenFile))) {
            oos.writeObject(danhSach);
            System.out.println("Ghi dữ liệu vào file '" + tenFile + "' thành công!");
        } catch (IOException e) {
            System.out.println("Lỗi khi ghi file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void docFile(String tenFile) {
        File file = new File(tenFile);
        if (!file.exists()) {
            System.out.println("File '" + tenFile + "' không tồn tại!");
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(tenFile))) {
            danhSach = (ArrayList<Sach>) ois.readObject();
            System.out.println("Đọc dữ liệu từ file '" + tenFile + "' thành công! (Đã tải " + danhSach.size() + " đầu sách)");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Lỗi khi đọc file: " + e.getMessage());
        }
    }
}

public class quanlythuvien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DSSach dsSach = new DSSach();
        String tenFile = "danhsachsach.dat"Nguye;
        int chon = -1;

        do {
            System.out.println("\n================ QUẢN LÝ THƯ VIỆN ================");
            System.out.println("1. Thêm sách giáo khoa");
            System.out.println("2. Thêm sách tham khảo");
            System.out.println("3. Hiển thị danh sách sách");
            System.out.println("4. Tìm kiếm sách theo mã");
            System.out.println("5. Xóa sách theo mã");
            System.out.println("6. Cập nhật thông tin sách theo mã");
            System.out.println("7. Tính tổng thành tiền của tất cả sách");
            System.out.println("8. Thống kê số lượng sách theo từng loại");
            System.out.println("9. Ghi danh sách sách ra file");
            System.out.println("10. Đọc danh sách sách từ file");
            System.out.println("0. Thoát chương trình");
            System.out.println("==================================================");
            System.out.print("Chọn chức năng (0-10): ");

            try {
                chon = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng chỉ nhập số nguyên!");
                continue;
            }

            switch (chon) {
                case 1: {
                    SachGiaoKhoa sgk = new SachGiaoKhoa();
                    sgk.nhapThongTin(sc);
                    dsSach.themSach(sgk);
                    break;
                }
                case 2: {
                    SachThamKhao stk = new SachThamKhao();
                    stk.nhapThongTin(sc);
                    dsSach.themSach(stk);
                    break;
                }
                case 3:
                    dsSach.hienThiDanhSach();
                    break;
                case 4: {
                    System.out.print("Nhập mã sách cần tìm: ");
                    String maTim = sc.nextLine();
                    Sach ketQua = dsSach.timKiemTheoMa(maTim);
                    if (ketQua != null) {
                        System.out.println("Đã tìm thấy sách:");
                        ketQua.hienThiThongTin();
                    } else {
                        System.out.println("Không tìm thấy sách có mã: " + maTim);
                    }
                    break;
                }
                case 5: {
                    System.out.print("Nhập mã sách cần xóa: ");
                    String maXoa = sc.nextLine();
                    dsSach.xoaSach(maXoa);
                    break;
                }
                case 6: {
                    System.out.print("Nhập mã sách cần cập nhật: ");
                    String maCapNhat = sc.nextLine();
                    dsSach.capNhatSach(maCapNhat, sc);
                    break;
                }
                case 7:
                    System.out.printf("Tổng thành tiền của tất cả sách trong thư viện: %,.2f VNĐ\n",
                            dsSach.tinhTongThanhTien());
                    break;
                case 8:
                    dsSach.thongKeSoLuong();
                    break;
                case 9:
                    dsSach.ghiFile(tenFile);
                    break;
                case 10:
                    dsSach.docFile(tenFile);
                    break;
                case 0:
                    System.out.println("Đã thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 0 đến 10!");
            }
        } while (chon != 0);

        sc.close();
    }
}
