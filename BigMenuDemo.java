package decision_marking;
import java.util.Scanner;
public class BigMenuDemo {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n===== MENU CHÍNH =====");
                System.out.println("1. Tính tiền mua hàng");
                System.out.println("2. Quản lý điểm học viên");
                System.out.println("3. Quản lý lương nhân viên");
                System.out.println("4. Thoát");
                System.out.print("Chọn: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    // ===== BÀI 1 =====
                    case 1:
                        System.out.print("Tên khách: ");
                        String ten = sc.nextLine();

                        System.out.print("Tên sản phẩm: ");
                        String sp = sc.nextLine();

                        System.out.print("Giá: ");
                        double gia = sc.nextDouble();

                        System.out.print("Số lượng: ");
                        int sl = sc.nextInt();

                        System.out.print("Có thẻ thành viên (true/false): ");
                        boolean tv = sc.nextBoolean();

                        double thanhTien = gia * sl;
                        double giam = tv ? thanhTien * 0.1 : 0;
                        double vat = (thanhTien - giam) * 0.08;
                        double tong = thanhTien - giam + vat;

                        System.out.println("\n--- HÓA ĐƠN ---");
                        System.out.println("Khách: " + ten);
                        System.out.println("Sản phẩm: " + sp);
                        System.out.println("Số lượng: " + sl);
                        System.out.println("Đơn giá: " + gia);
                        System.out.println("Thành tiền: " + thanhTien);
                        System.out.println("Giảm giá: " + giam);
                        System.out.println("VAT: " + vat);
                        System.out.println("Tổng thanh toán: " + tong);
                        break;

                    // ===== BÀI 2 =====
                    case 2:
                        int count = 0;
                        double sum = 0;
                        double max = Double.MIN_VALUE;
                        double min = Double.MAX_VALUE;

                        while (true) {
                            System.out.print("Nhập điểm (-1 để thoát): ");
                            double d = sc.nextDouble();

                            if (d == -1) break;

                            if (d < 0 || d > 10) {
                                System.out.println("Điểm không hợp lệ!");
                                continue;
                            }

                            // xếp loại
                            if (d < 5) System.out.println("Yếu");
                            else if (d < 7) System.out.println("Trung bình");
                            else if (d < 8) System.out.println("Khá");
                            else if (d < 9) System.out.println("Giỏi");
                            else System.out.println("Xuất sắc");

                            count++;
                            sum += d;
                            if (d > max) max = d;
                            if (d < min) min = d;
                        }

                        System.out.println("Số HV: " + count);
                        System.out.println("Tổng điểm: " + sum);
                        if (count > 0) {
                            System.out.println("Max: " + max);
                            System.out.println("Min: " + min);
                        }
                        break;

                    // ===== BÀI 3 =====
                    case 3:
                        int nv = 0;
                        double tongLuong = 0;
                        double maxLuong = Double.MIN_VALUE;
                        double minLuong = Double.MAX_VALUE;

                        while (true) {
                            System.out.print("Nhập lương (-1 để thoát): ");
                            double l = sc.nextDouble();

                            if (l == -1) break;

                            if (l < 0 || l > 500_000_000) {
                                System.out.println("Lương không hợp lệ!");
                                continue;
                            }

                            // phân loại
                            if (l < 5_000_000) System.out.println("Thu nhập thấp");
                            else if (l < 15_000_000) System.out.println("Trung bình");
                            else if (l < 50_000_000) System.out.println("Khá");
                            else System.out.println("Cao");

                            nv++;
                            tongLuong += l;
                            if (l > maxLuong) maxLuong = l;
                            if (l < minLuong) minLuong = l;
                        }

                        System.out.println("Số NV: " + nv);
                        System.out.println("Tổng lương: " + tongLuong);
                        if (nv > 0) {
                            System.out.println("Max: " + maxLuong);
                            System.out.println("Min: " + minLuong);
                        }
                        break;

                    case 4:
                        System.out.println("Thoát!");
                        break;

                    default:
                        System.out.println("Chọn sai!");
                }

            } while (choice != 4);

            sc.close();
        }
    }

