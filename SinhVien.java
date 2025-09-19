import java.util.Scanner;

/**
 * Lop SinhVien de quan ly thong tin cua sinh vien
 */
public class SinhVien {
    // Cac thuoc tinh cua sinh vien
    private String hoTen;
    private String MSV;
    private String ngaySinh;
    private String lop;

    // Constructor mac dinh
    public SinhVien() {
    }

    // Constructor co tham so
    public SinhVien(String hoTen, String MSV, String ngaySinh, String lop) {
        this.hoTen = hoTen;
        this.MSV = MSV;
        this.ngaySinh = ngaySinh;
        this.lop = lop;
    }

    // Cac phuong thuc getter
    public String getHoTen() {
        return hoTen;
    }

    public String getMSV() {
        return MSV;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getLop() {
        return lop;
    }

    // Cac phuong thuc setter
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public void setMSV(String MSV) {
        this.MSV = MSV;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public void setLop(String lop) {
        this.lop = lop;
    }

    // Phuong thuc nhap thong tin sinh vien
    public void nhapThongTin() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap ho ten sinh vien: ");
        this.hoTen = scanner.nextLine();

        System.out.print("Nhap ma so sinh vien (MSV): ");
        this.MSV = scanner.nextLine();

        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        this.ngaySinh = scanner.nextLine();

        System.out.print("Nhap lop: ");
        this.lop = scanner.nextLine();
    }

    // Phuong thuc hien thi thong tin sinh vien
    public void hienThiThongTin() {
        System.out.println("=== THONG TIN SINH VIEN ===");
        System.out.println("Ho ten: " + hoTen);
        System.out.println("MSV: " + MSV);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Lop: " + lop);
        System.out.println("==========================");
    }

    // Override phuong thuc toString
    @Override
    public String toString() {
        return "SinhVien{" +
                "hoTen='" + hoTen + '\'' +
                ", MSV='" + MSV + '\'' +
                ", ngaySinh='" + ngaySinh + '\'' +
                ", lop='" + lop + '\'' +
                '}';
    }
}