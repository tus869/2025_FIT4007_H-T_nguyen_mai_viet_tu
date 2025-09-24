import java.util.ArrayList;

class Player {
    private String hoTen;
    private String viTri;

    public Player(String hoTen, String viTri) {
        this.hoTen = hoTen;
        this.viTri = viTri;
    }

    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }

    public String getViTri() { return viTri; }
    public void setViTri(String viTri) { this.viTri = viTri; }

    public void inThongTin() {
        System.out.println("- " + hoTen + " (" + viTri + ")");
    }
}

class Team {
    private String tenDoi;
    private ArrayList<Player> dsCauThu;

    public Team(String tenDoi) {
        this.tenDoi = tenDoi;
        this.dsCauThu = new ArrayList<>();
    }

    public String getTenDoi() { return tenDoi; }
    public void setTenDoi(String tenDoi) { this.tenDoi = tenDoi; }

    public void themCauThu(Player p) {
        dsCauThu.add(p);
    }

    public void inThongTinDoi() {
        System.out.println("Đội bóng: " + tenDoi);
        System.out.println("Danh sách cầu thủ:");
        for (Player p : dsCauThu) {
            p.inThongTin();
        }
    }
}


public class bai_2 {
    public static void main(String[] args) {

        Team team = new Team("CLB Hà Nội");

        Player p1 = new Player("Nguyen Van A", "Tiền đạo");
        Player p2 = new Player("Tran Van B", "Hậu vệ");
        Player p3 = new Player("Le Van C", "Thủ môn");


        team.themCauThu(p1);
        team.themCauThu(p2);
        team.themCauThu(p3);

        team.inThongTinDoi();
    }
}
