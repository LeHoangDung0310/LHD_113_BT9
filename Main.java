import java.util.Scanner;
import java.util.ArrayList;

/**
 * Lop Main de demo chuong trinh quan ly thu vien
 */
public class Main {
    public static void main(String[] args) {
        QuanLyThuVien thuVien = new QuanLyThuVien();
        Scanner scanner = new Scanner(System.in);

        // Them du lieu mau de demo
        themDuLieuMau(thuVien);

        int luaChon;
        do {
            thuVien.hienThiMenu();
            luaChon = scanner.nextInt();
            scanner.nextLine(); // Doc bo ky tu xuong dong

            switch (luaChon) {
                case 1:
                    themTheMuonMoi(thuVien);
                    break;
                case 2:
                    thuVien.nhapDanhSachTheMuon();
                    break;
                case 3:
                    thuVien.hienThiTatCaTheMuon();
                    break;
                case 4:
                    thuVien.timSinhVienCanTraCuoiThang();
                    break;
                case 5:
                    timTheoMSV(thuVien, scanner);
                    break;
                case 6:
                    timTheoTen(thuVien, scanner);
                    break;
                case 0:
                    System.out.println("Cam on ban da su dung chuong trinh!");
                    break;
                default:
                    System.out.println("Lua chon khong hop le! Vui long chon lai.");
            }

            if (luaChon != 0) {
                System.out.println("\nNhan Enter de tiep tuc...");
                scanner.nextLine();
            }

        } while (luaChon != 0);

        scanner.close();
    }

    // Them du lieu mau de demo
    private static void themDuLieuMau(QuanLyThuVien thuVien) {
        // Sinh vien 1
        SinhVien sv1 = new SinhVien("Nguyen Van A", "SV001", "01/01/2000", "KHMT01");
        TheMuon tm1 = new TheMuon("PM001", "01/09/2025", "30/09/2025", "S001", "Java Programming", sv1);
        thuVien.themTheMuon(tm1);

        // Sinh vien 2
        SinhVien sv2 = new SinhVien("Tran Thi B", "SV002", "15/03/2001", "KHMT02");
        TheMuon tm2 = new TheMuon("PM002", "05/09/2025", "30/09/2025", "S002", "Data Structures", sv2);
        thuVien.themTheMuon(tm2);

        // Sinh vien 3
        SinhVien sv3 = new SinhVien("Le Van C", "SV003", "20/07/1999", "KHMT01");
        TheMuon tm3 = new TheMuon("PM003", "10/09/2025", "15/10/2025", "S003", "Database Systems", sv3);
        thuVien.themTheMuon(tm3);

        System.out.println("Da them " + thuVien.getSoLuongTheMuon() + " the muon mau vao he thong.");
    }

    // Them the muon moi
    private static void themTheMuonMoi(QuanLyThuVien thuVien) {
        TheMuon theMuon = new TheMuon();
        theMuon.nhapThongTin();
        thuVien.themTheMuon(theMuon);
    }

    // Tim the muon theo MSV
    private static void timTheoMSV(QuanLyThuVien thuVien, Scanner scanner) {
        System.out.print("Nhap MSV can tim: ");
        String MSV = scanner.nextLine();

        TheMuon ketQua = thuVien.timTheoMSV(MSV);
        if (ketQua != null) {
            System.out.println("\n=== KET QUA TIM KIEM ===");
            ketQua.hienThiThongTin();
        } else {
            System.out.println("Khong tim thay sinh vien co MSV: " + MSV);
        }
    }

    // Tim the muon theo ten
    private static void timTheoTen(QuanLyThuVien thuVien, Scanner scanner) {
        System.out.print("Nhap ten sinh vien can tim: ");
        String hoTen = scanner.nextLine();

        ArrayList<TheMuon> ketQua = thuVien.timTheoTen(hoTen);
        if (!ketQua.isEmpty()) {
            System.out.println("\n=== KET QUA TIM KIEM ===");
            System.out.println("Tim thay " + ketQua.size() + " sinh vien:");

            for (int i = 0; i < ketQua.size(); i++) {
                System.out.println("\n--- KET QUA " + (i + 1) + " ---");
                ketQua.get(i).hienThiThongTin();
            }
        } else {
            System.out.println("Khong tim thay sinh vien co ten: " + hoTen);
        }
    }

    // Demo nhanh cac chuc nang
    public static void demoNhanh() {
        System.out.println("=== DEMO NHANH CHUONG TRINH ===");

        // Tao sinh vien
        SinhVien sv = new SinhVien("Nguyen Van Demo", "DEMO001", "01/01/2000", "DEMO");
        System.out.println("1. Tao sinh vien:");
        sv.hienThiThongTin();

        // Tao the muon
        TheMuon tm = new TheMuon("PM_DEMO", "01/09/2025", "30/09/2025", "S_DEMO", "Sach Demo", sv);
        System.out.println("\n2. Tao the muon:");
        tm.hienThiThongTin();

        // Kiem tra can tra cuoi thang
        System.out.println("\n3. Kiem tra can tra cuoi thang: " + tm.canTraCuoiThang());

        System.out.println("\n=== KET THUC DEMO ===");
    }
}