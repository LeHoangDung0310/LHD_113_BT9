import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Lop TheMuon de quan ly thong tin muon sach cua sinh vien
 */
public class TheMuon {
    // Cac thuoc tinh cua the muon
    private String soPhieuMuon;
    private String ngayMuon;
    private String hanTra;
    private String soHieuSach;
    private String tenSach;
    private SinhVien sinhVien;

    // Constructor mac dinh
    public TheMuon() {
        this.sinhVien = new SinhVien();
    }

    // Constructor co tham so
    public TheMuon(String soPhieuMuon, String ngayMuon, String hanTra,
            String soHieuSach, String tenSach, SinhVien sinhVien) {
        this.soPhieuMuon = soPhieuMuon;
        this.ngayMuon = ngayMuon;
        this.hanTra = hanTra;
        this.soHieuSach = soHieuSach;
        this.tenSach = tenSach;
        this.sinhVien = sinhVien;
    }

    // Cac phuong thuc getter
    public String getSoPhieuMuon() {
        return soPhieuMuon;
    }

    public String getNgayMuon() {
        return ngayMuon;
    }

    public String getHanTra() {
        return hanTra;
    }

    public String getSoHieuSach() {
        return soHieuSach;
    }

    public String getTenSach() {
        return tenSach;
    }

    public SinhVien getSinhVien() {
        return sinhVien;
    }

    // Cac phuong thuc setter
    public void setSoPhieuMuon(String soPhieuMuon) {
        this.soPhieuMuon = soPhieuMuon;
    }

    public void setNgayMuon(String ngayMuon) {
        this.ngayMuon = ngayMuon;
    }

    public void setHanTra(String hanTra) {
        this.hanTra = hanTra;
    }

    public void setSoHieuSach(String soHieuSach) {
        this.soHieuSach = soHieuSach;
    }

    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public void setSinhVien(SinhVien sinhVien) {
        this.sinhVien = sinhVien;
    }

    // Phuong thuc nhap thong tin the muon
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== NHAP THONG TIN THE MUON ===");

        System.out.print("Nhap so phieu muon: ");
        this.soPhieuMuon = scanner.nextLine();

        System.out.print("Nhap ngay muon (dd/mm/yyyy): ");
        this.ngayMuon = scanner.nextLine();

        System.out.print("Nhap han tra (dd/mm/yyyy): ");
        this.hanTra = scanner.nextLine();

        System.out.print("Nhap so hieu sach: ");
        this.soHieuSach = scanner.nextLine();

        System.out.print("Nhap ten sach: ");
        this.tenSach = scanner.nextLine();

        System.out.println("\n=== NHAP THONG TIN SINH VIEN ===");
        this.sinhVien.nhapThongTin();
    }

    // Phuong thuc hien thi thong tin the muon
    public void hienThiThongTin() {
        System.out.println("=== THONG TIN THE MUON ===");
        System.out.println("So phieu muon: " + soPhieuMuon);
        System.out.println("Ngay muon: " + ngayMuon);
        System.out.println("Han tra: " + hanTra);
        System.out.println("So hieu sach: " + soHieuSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("");
        this.sinhVien.hienThiThongTin();
    }

    // Kiem tra xem sach co can tra vao cuoi thang khong
    public boolean canTraCuoiThang() {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate hanTraDate = LocalDate.parse(hanTra, formatter);
            LocalDate cuoiThang = LocalDate.now().withDayOfMonth(
                    LocalDate.now().lengthOfMonth());

            return hanTraDate.equals(cuoiThang);
        } catch (DateTimeParseException e) {
            System.out.println("Loi dinh dang ngay: " + hanTra);
            return false;
        }
    }

    // Kiem tra xem sach co qua han khong
    public boolean quaHan() {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            LocalDate hanTraDate = LocalDate.parse(hanTra, formatter);
            LocalDate homNay = LocalDate.now();

            return homNay.isAfter(hanTraDate);
        } catch (DateTimeParseException e) {
            System.out.println("Loi dinh dang ngay: " + hanTra);
            return false;
        }
    }

    @Override
    public String toString() {
        return "TheMuon{" +
                "soPhieuMuon='" + soPhieuMuon + '\'' +
                ", ngayMuon='" + ngayMuon + '\'' +
                ", hanTra='" + hanTra + '\'' +
                ", soHieuSach='" + soHieuSach + '\'' +
                ", tenSach='" + tenSach + '\'' +
                ", sinhVien=" + sinhVien +
                '}';
    }
}