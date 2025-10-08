package bai1;

import java.util.Scanner;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Bước 1: khai báo mảng một chiều số thực để lưu trữ điểm sinh viên
        System.out.println("Nhập số sinh viên cần quản lý: ");
        //khai báo và khởi tạo biến currentIndex = 0, chỉ số phần tử nhỏ nhất khi chưa chứa điểm sinh viên
        int currentIndex = 0;
        int cntStudents = Integer.parseInt(sc.nextLine());
        float[] scores = new float[cntStudents];

        //Bước 2: In danh sách điểm và thực hiện các yêu cầu
        do {
            System.out.println("************QUẢN LÝ ĐIỂM SV***********");
            System.out.println("1. Nhập danh sách điểm sinh viên");
            System.out.println("2. In danh sách điểm");
            System.out.println("3. Tính điểm trung bình của các sinh viên");
            System.out.println("4. Tìm điểm cao nhất và thấp nhất");
            System.out.println("5. Đếm số lượng sinh viên đạt và trượt");
            System.out.println("6. Sắp xếp điểm tăng dần");
            System.out.println("7. Thống kê số lượng sinh viên giỏi và xuất sắc");
            System.out.println("8. Tìm kiếm điểm trong danh sách sinh viên");
            System.out.println("9. Thoát");
            System.out.println("Lựa chọn của bạn: ");
            int choie = Integer.parseInt(sc.nextLine()); //biến choie để lưu trữ lại dữ liệu người dùng chọn

            switch (choie) {
                case 1:
                    System.out.println("Nhập số sinh viên vần nhập điểm: ");
                    int cntScores = Integer.parseInt(sc.nextLine());
                    for (int i = 0; i < cntScores; i++) {
                        System.out.printf("Nhập điểm sinh viên thứ %d: \n", (i + 1));
                        scores[currentIndex] = Float.parseFloat(sc.nextLine());
                        currentIndex++;
                    }
                    break;
                case 2:
                    System.out.println("Danh sách điểm sinh viên: ");
                    for (int i = 0; i < currentIndex; i++) {
                        System.out.printf("%.1f\t, ", scores[i]);
                    }
                    break;
                case 3:
                    // tính tổng điểm sau đó mới tính điểm trung bình
                    float sumScores = 0;
                    for (int i = 0; i < currentIndex; i++) {
                       sumScores  += scores[i];
                    }
                    System.out.printf("Điểm trung bình của các sinh viên là: " + sumScores/currentIndex);
                    break;
                case 4:
                    //tìm điểm cao nhất và thấp nhất
                    float min = scores[0];
                    float max = scores[0];
                    for (int i = 0; i < currentIndex; i++) {
                        if (min > scores[i]) {
                            min = scores[i];
                        }
                        if (max < scores[i]) {
                            max = scores[i];
                        }
                    }
                    System.out.printf("Điểm sinh viên cao nhất là: %.1f\n", max);
                    System.out.printf("Điểm sinh viên thấp nhất là: %.1f\n", min);
                    break;
                case 5:
                    /*
                    * Đếm số lượng sv đạt và trượt
                    * B1: Khai báo và khởi tạo số lượng sv đạt
                    * B2: Duyệt từng phần tử và tính số sinh viên đạt
                    * B3: in ra số lượng sv đạt và trượt
                    * */
                    int cntPass = 0;
                    for (int i = 0; i < currentIndex; i++) {
                        if (scores[i] >5) {
                            cntPass++;
                        }
                    }
                    System.out.printf("Số lượng sinh viên đạt là: %d\n", cntPass);
                    System.out.printf("Số lượng sinh viên trượt là: %d\n", currentIndex-cntPass);
                    break;
                case 6:
                    //sắp xếp điểm tăng dần sử dụng thuật toán hoán đổi
                    for  (int i = 0; i < currentIndex - 1; i++) {
                        for (int j = i + 1; j < currentIndex; j++) {
                            if (scores[i] < scores[j]) {
                                //bài toán sắp xếp tăng dần nên nếu số trước lớn hơn số sau thì
                                // ta dùng biến trung gian để dổi chỗ:
                                float temp = scores[i];
                                scores[i] = scores[j];
                                scores[j] = temp;
                            }
                        }
                    }
                    System.out.println("Đã sắp xếp mảng tăng dần");
                    break;
                case 7:
                    //Thống kê số lượng sinh viên giỏi và xuất sắc
                    int cntgioi = 0;
                    for  (int i = 0; i < currentIndex; i++) {
                        if (scores[i] >= 8) {
                            cntgioi++;
                        }
                    }
                    System.out.printf("Số lượng sinh viên giỏi và xuất sắc là: %d\n", cntgioi);
                    break;
                case 8:
                    //Tìm kiếm điểm trong danh sách sinh viên
                    System.out.println("Mời nhập vào điểm cần tìm: ");
                    float seachScore = Float.parseFloat(sc.nextLine());

                    //Nếu mảng chưa được sắp xếp tăng dần thì tìm kiếm tuyến tính
                    //Nếu mẳng đã được sắp xếp thì tìm kiếm nhị phân
                    int left = 0;
                    int right = currentIndex - 1;
                    int mid = 0;
                    boolean isExist = false;

                    while  (left <= right) {
                        //Tìm chỉ số trung vị của mảng
                        mid = (left + right) / 2;
                        if (scores[mid] > seachScore) {
                          //Giá trị cần tìm nằm bên trái
                            right = mid - 1;
                        }else if (scores[mid] < seachScore) {
                            //Giá trị cần tìm nằm ở bên phải
                            left = mid + 1;
                        }else {
                            //tìm thấy giá trị cần tìm nằm ở vị trí trung vị
                            isExist = true;
                            break;
                        }
                    }
                    if (isExist) {
                        System.out.printf("Tìm thấy phần tử có giá trị %.1f ở vị trí %d\n", seachScore, mid);
                    }else {
                        System.out.println("Điểm bạn nhập không có trong danh sách");
                    }
                    break;
                case 9:
                    System.out.println("Kết thúc chương trình");
                    System.exit(0);
                default:
                    System.err.println("Xin vui lòng chọn từ 1 đến 9");
            }
        } while (true);

    }
}
