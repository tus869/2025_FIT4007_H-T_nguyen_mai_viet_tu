import java.io.*;
import java.util.ArrayList;
public class QuanLyNhanSu {
    private ArrayList<NhanVien> danhSach;

    public QuanLyNhanSu() {
        this.danhSach = new ArrayList<>();
    }

    // Ham tu Bai 12
    public void themNhanVien(NhanVien nv) {
        this.danhSach.add(nv);
    }

    // Ham tu Bai 12
    public void inDanhSach() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }
        for (NhanVien nv : this.danhSach) {
            System.out.println("Ten: " + nv.getTen() + ", Luong: " + nv.tinhLuong());
        }
    }

    // TODO 2: Tao phuong thuc 'public void luuFile(String tenFile)'
    public void luuFile(String tenFile) {
        try (FileOutputStream fos = new FileOutputStream(tenFile);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(this.danhSach);
            System.out.println("Luu file thanh cong!");
        } catch (IOException e) {
            System.out.println("Loi khi luu file: " + e.getMessage());
            e.printStackTrace();
        }
    }
    // TODO 4: Tao phuong thuc 'public void docFile(String tenFile)'
    public void docFile(String tenFile) {
        try (FileInputStream fis = new FileInputStream(tenFile);
             ObjectInputStream ois = new ObjectInputStream(fis)) {

            // TODO 5: Goi phuong thuc 'readObject()' de doc doi tuong len
            this.danhSach = (ArrayList<NhanVien>) ois.readObject();

            System.out.println("Doc file thanh cong!");
        } catch (FileNotFoundException e) {
            System.out.println("Khong tim thay file de doc! Tao danh sach moi.");
            this.danhSach = new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            // Bat 2 loai Exception cung luc
            System.out.println("Loi khi doc file: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
