import java.util.Scanner;
class Circle {
    private double r;

    public Circle() {
        this.r = 1;
    }
    public Circle(double r) {
        this.r = r;
    }
    public double getR() {
        return r;
    }
    public void setR(double r) {
        this.r = r;
    }

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ban kinh r: ");
        this.r = sc.nextDouble();
    }

    public void output() {
        System.out.println("Thong tin hinh tron:");
        System.out.println("Ban kinh r: " + r);
    }
    public double dienTich() {
        return Math.PI * r * r;
    }

    public double chuVi() {
        return 2 * Math.PI * r;
    }
}

public class bai_lap_4 {
    public static void main(String[] args) {
        Circle c1 = new Circle();
        c1.output();

        System.out.println();
        System.out.println("Nhap hinh tron:");
        c1.input();

        System.out.println();
        c1.output();
        System.out.println("Dien tich hinh tron: " + c1.dienTich());
        System.out.println("Chu vi hinh tron: " + c1.chuVi());
    }
}
