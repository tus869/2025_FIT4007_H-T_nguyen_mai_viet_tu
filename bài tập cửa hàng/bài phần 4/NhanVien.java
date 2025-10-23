import java.io.Serializable;

public abstract class NhanVien implements Serializable {

    private static final long serialVersionUID = 1L;

    protected String maNV;
    protected String ten;

    // TODO: ÁP DỤNG 'transient'
    // Giả sử 'luongCoBan' là thông tin nhạy cảm (như password)
    // và chúng ta KHÔNG MUỐN lưu nó xuống file.
    private transient double luongCoBan;

    public NhanVien(String maNV, String ten, double luongCoBan) {
        this.maNV = maNV;
        this.ten = ten;
        this.luongCoBan = luongCoBan;
    }

    public abstract double tinhLuong();

    public String getTen() {
        return this.ten;
    }

    // (Getter cho luongCoBan nếu cần, nhưng không bắt buộc)
    public double getLuongCoBan() {
        return this.luongCoBan;
    }
}