import java.util.Scanner;

class SanPham {
    String maSP;
    String tenSP;
    double gia;
    int soLuong;

    void nhapSanPham(Scanner sc) {
        System.out.print("Nhập mã SP: ");
        maSP = sc.nextLine();
        System.out.print("Nhập tên SP: ");
        tenSP = sc.nextLine();
        System.out.print("Nhập giá: ");
        gia = sc.nextDouble();
        System.out.print("Nhập số lượng: ");
        soLuong = sc.nextInt();
        sc.nextLine();
    }

    void xuatSanPham() {
        System.out.println("Mã: " + maSP + " | Tên: " + tenSP + " | Giá: " + gia + " | SL: " + soLuong + " | Tổng: " + tinhTongTien());
    }

    double tinhTongTien() {
        return gia * soLuong;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số lượng sản phẩm: ");
        int n = sc.nextInt();
        sc.nextLine();

        SanPham[] ds = new SanPham[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Nhập sản phẩm thứ " + (i + 1) + ":");
            ds[i] = new SanPham();
            ds[i].nhapSanPham(sc);
        }

        System.out.println("\nDANH SÁCH SẢN PHẨM:");
        for (SanPham sp : ds) {
            sp.xuatSanPham();
        }

        if (n > 0) {
            SanPham max = ds[0];
            for (int i = 1; i < n; i++) {
                if (ds[i].gia > max.gia) {
                    max = ds[i];
                }
            }
            System.out.println("\nSẢN PHẨM GIÁ CAO NHẤT:");
            max.xuatSanPham();
        }
    }
}
