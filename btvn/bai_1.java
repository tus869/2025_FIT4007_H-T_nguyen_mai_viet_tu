import java.util.ArrayList;

class Course {
    private String tenMon;
    private int soTinChi;

    public Course(String tenMon, int soTinChi) {
        this.tenMon = tenMon;
        this.soTinChi = soTinChi;
    }

    public String getTenMon() { return tenMon; }
    public void setTenMon(String tenMon) { this.tenMon = tenMon; }

    public int getSoTinChi() { return soTinChi; }
    public void setSoTinChi(int soTinChi) { this.soTinChi = soTinChi; }

    public void inThongTin() {
        System.out.println("Môn: " + tenMon + " (" + soTinChi + " tín chỉ)");
    }
}

class Student {
    private String maSV;
    private String hoTen;
    private ArrayList<Course> dsMonHoc;

    public Student(String maSV, String hoTen) {
        this.maSV = maSV;
        this.hoTen = hoTen;
        this.dsMonHoc = new ArrayList<>();
    }

    public String getMaSV() { return maSV; }
    public void setMaSV(String maSV) { this.maSV = maSV; }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public void themMonHoc(Course mon) {
        dsMonHoc.add(mon);
    }

    public void inDanhSachMon() {
        System.out.println("Sinh viên: " + maSV + " - " + hoTen);
        System.out.println("Danh sách môn học:");
        for (Course c : dsMonHoc) {
            c.inThongTin();
        }
    }
}

public class bai_1 {
    public static void main(String[] args) {

        Course c1 = new Course("Lập trình Java", 3);
        Course c2 = new Course("Cấu trúc dữ liệu", 4);
        Course c3 = new Course("Cơ sở dữ liệu", 3);

        Student sv1 = new Student("SV01", "Nguyen Van A");
        sv1.themMonHoc(c1);
        sv1.themMonHoc(c2);

        Student sv2 = new Student("SV02", "Tran Thi B");
        sv2.themMonHoc(c1);
        sv2.themMonHoc(c3);

        sv1.inDanhSachMon();
        System.out.println("-----------------------------");
        sv2.inDanhSachMon();
    }
}
