import java.util.Scanner;
public class TimGIaTriLonNhat {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] arr;
        int doDai;
        do {
            System.out.println("Nhập độ dài mảng cần tìm");
            doDai=scanner.nextInt();
            if(doDai > 20){
                System.out.println("Vui lòng nhập độ dài từ 20 trở về");
            }
        }while (doDai > 20);
        arr = new int[doDai];
        int i = 0;
        while (i < arr.length){
            System.out.println("Nhập số thứ "+(i+1));
            arr[i] = scanner.nextInt();
            i++;
        }
        System.out.print("Các số của bạn là : ");
        for (int k = 0;k < arr.length;k++){
            System.out.print(arr[k]+" ");
        }
        System.out.println();
        int max = arr[0];
        for (int j =0;j<arr.length;j++){
            if (arr[j]>max){
                    max =arr[j];
            }
        }
        System.out.println("Số lớn nhất là : "+max);
    }
}
