import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        // 1. Dùng do-while bắt nhập lại giống hệt code cũ của bạn
        do {
            System.out.print("Nhập số phần tử của mảng: ");
            if (sc.hasNextInt()) {
                n = sc.nextInt();
                if (n <= 0) {
                    // In đúng câu thông báo theo yêu cầu đề bài
                    System.out.println("Mảng không có phần tử. Vui lòng nhập lại!");
                } else {
                    break; // Nhập đúng > 0 thì thoát vòng lặp
                }
            } else {
                System.out.println("Lỗi: Vui lòng nhập số nguyên!");
                sc.next(); // Dọn dẹp bộ đệm
            }
        } while (true);

        // 2. Khởi tạo và nhập các phần tử của mảng
        int[] arr = new int[n];
        System.out.println("Nhập các phần tử của mảng:");
        for (int i = 0; i < n; i++) {
            System.out.print("Phần tử thứ " + (i + 1) + ": ");
            if (sc.hasNextInt()) {
                arr[i] = sc.nextInt();
            } else {
                System.out.println("Lỗi: Vui lòng nhập số nguyên!");
                sc.next();
                i--;
            }
        }

        // 3. Xử lý sắp xếp chẵn đầu, lẻ cuối
        int[] temp = new int[n];
        int index = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 == 0) {
                temp[index++] = arr[i];
            }
        }
        for (int i = 0; i < n; i++) {
            if (arr[i] % 2 != 0) {
                temp[index++] = arr[i];
            }
        }
        for (int i = 0; i < n; i++) {
            arr[i] = temp[i];
        }

        // 4. In kết quả
        System.out.println("Mảng sau khi sắp xếp:");
        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}