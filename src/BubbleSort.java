import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Nhập số lượng phần tử của mảng: ");
                int size = Integer.parseInt(input.nextLine());

                if (size <= 0) {
                    System.out.println("Số lượng phần tử phải lớn hơn 0.");
                    continue;
                }

                int[] arr = new int[size];
                System.out.println("Nhập các phần tử của mảng:");
                for (int i = 0; i < size; i++) {
                    while (true) {
                        try {
                            System.out.print("Phần tử thứ " + (i + 1) + ": ");
                            arr[i] = Integer.parseInt(input.nextLine());
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Giá trị phải là số nguyên. Nhập lại.");
                        }
                    }
                }

                bubbleSort(arr);
                System.out.println("Mảng sau khi sắp xếp giảm dần: ");
                for (int i = 0; i < size; i++) {
                    System.out.print(arr[i] + " ");
                }

                break;
            } catch (NumberFormatException e) {
                System.out.println("Nhập sai giá trị. Nhập lại.");
            }
        }

        input.close();
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - 1 - i; j++) {

                if (arr[j] < arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
