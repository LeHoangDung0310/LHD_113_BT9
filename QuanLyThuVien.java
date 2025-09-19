import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;

/**
 * Lop QuanLyThuVien de quan ly danh sach sinh vien va the muon
 */
public class QuanLyThuVien {
    private ArrayList<TheMuon> danhSachTheMuon;

    // Constructor
    public QuanLyThuVien() {
        this.danhSachTheMuon = new ArrayList<>();
    }

    // Them the muon vao danh sach
    public void themTheMuon(TheMuon theMuon) {
        danhSachTheMuon.add(theMuon);
        System.out.println("Da them the muon thanh cong!");
    }

    // Nhap danh sach the muon
    public void nhapDanhSachTheMuon() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhap so luong the muon: ");
        int soLuong = scanner.nextInt();
        scanner.nextLine(); // Doc bo ky tu xuong dong

        for (int i = 0; i < soLuong; i++) {
            System.out.println("\n=== NHAP THE MUON THU " + (i + 1) + " ===");
            TheMuon theMuon = new TheMuon();
            theMuon.nhapThongTin();
            danhSachTheMuon.add(theMuon);
        }

        System.out.println("\nDa nhap thanh cong " + soLuong + " the muon!");
    }

    // Hien thi tat ca the muon
    public void hienThiTatCaTheMuon() {
        if (danhSachTheMuon.isEmpty()) {
            System.out.println("Danh sach the muon trong!");
            return;
        }

        System.out.println("\n=== DANH SACH TAT CA THE MUON ===");
        for (int i = 0; i < danhSachTheMuon.size(); i++) {
            System.out.println("\n--- THE MUON " + (i + 1) + " ---");
            danhSachTheMuon.get(i).hienThiThongTin();
        }
    }

    // Tim danh sach sinh vien can tra sach cuoi thang
    public void timSinhVienCanTraCuoiThang() {
        ArrayList<TheMuon> danhSachCanTra = new ArrayList<>();

        for (TheMuon theMuon : danhSachTheMuon) {
            if (theMuon.canTraCuoiThang()) {
                danhSachCanTra.add(theMuon);
            }
        }

        if (danhSachCanTra.isEmpty()) {
            System.out.println("\nKhong co sinh vien nao can tra sach vao cuoi thang nay.");
            return;
        }

        System.out.println("\n=== DANH SACH SINH VIEN CAN TRA SACH CUOI THANG ===");
        System.out.println("Ngay cuoi thang: " + LocalDate.now().withDayOfMonth(
                LocalDate.now().lengthOfMonth()));
        System.out.println("So luong: " + danhSachCanTra.size() + " sinh vien");
        System.out.println();

        for (int i = 0; i < danhSachCanTra.size(); i++) {
            TheMuon theMuon = danhSachCanTra.get(i);
            System.out.println((i + 1) + ". Ho ten: " + theMuon.getSinhVien().getHoTen());
            System.out.println("   MSV: " + theMuon.getSinhVien().getMSV());
            System.out.println("   Lop: " + theMuon.getSinhVien().getLop());
            System.out.println("   Ten sach: " + theMuon.getTenSach());
            System.out.println("   So hieu sach: " + theMuon.getSoHieuSach());
            System.out.println("   Han tra: " + theMuon.getHanTra());
            System.out.println("   ---");
        }
    }

    // Tim sinh vien theo MSV
    public TheMuon timTheoMSV(String MSV) {
        for (TheMuon theMuon : danhSachTheMuon) {
            if (theMuon.getSinhVien().getMSV().equals(MSV)) {
                return theMuon;
            }
        }
        return null;
    }

    // Tim sinh vien theo ten
    public ArrayList<TheMuon> timTheoTen(String hoTen) {
        ArrayList<TheMuon> ketQua = new ArrayList<>();

        for (TheMuon theMuon : danhSachTheMuon) {
            if (theMuon.getSinhVien().getHoTen().toLowerCase()
                    .contains(hoTen.toLowerCase())) {
                ketQua.add(theMuon);
            }
        }
        return ketQua;
    }

    // Hien thi menu
    public void hienThiMenu() {
        System.out.println("\n=== HE THONG QUAN LY THU VIEN ===");
        System.out.println("1. Them the muon moi");
        System.out.println("2. Nhap danh sach the muon");
        System.out.println("3. Hien thi tat ca the muon");
        System.out.println("4. Tim sinh vien can tra sach cuoi thang");
        System.out.println("5. Tim the muon theo MSV");
        System.out.println("6. Tim the muon theo ten sinh vien");
        System.out.println("0. Thoat");
        System.out.print("Chon chuc nang: ");
    }

    // Lay so luong the muon
    public int getSoLuongTheMuon() {
        return danhSachTheMuon.size();
    }
}