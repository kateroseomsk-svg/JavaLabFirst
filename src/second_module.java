import java.util.Scanner;
import java.util.Random;

public class second_module {
    static Scanner scanner = new Scanner(System.in);

    public static int[] Generate_array(int n) {
        Random random = new Random();
        int[] massive = new int[n];
        for (int i = 0; i < n; i++) {
            massive[i] = random.nextInt(201) - 100;
        }
        return massive;
    }
    public static void Print_array(int[] array){
        System.out.println("Массив: ");
        System.out.println();
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        System.out.println();
    }

    public static int[] Print_elements(int n){
        int[] massive = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Введите " + (i + 1) + " эл-т массива: ");
            massive[i] = scanner.nextInt();
        }
        return massive;
    }

    public static int Sum_elements(int[] array){
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return sum;
    }

    public static int Even_elements(int[] array){
        int divides = 0;
        for(int i = 0; i < array.length; i++){
            if(array[i] % 2 == 0) divides++;
        }
       return divides;
    }

    public static int belongToSegment(int[] arr, int a, int b){
        int belongs = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] >= a && arr[i] <= b){
                belongs++;
            }
        }
        return belongs;
    }

    public static boolean Positive_elements(int[] array){
        for (int i = 0; i < array.length; i++) {
            if (array[i] <= 0) {
                return false;
            }
        }
        return true;
    }

    public static void Reversed(int[] array){
        int left = 0;
        int rigth = array.length - 1;
        while(left < rigth){
            int tmp = array[left];
            array[left] = array[rigth];
            array[rigth] = tmp;
            left++;
            rigth--;
        }
    }
    public static void main(String[] args){

        System.out.println("Введите кол-во эл-в массива: ");
        int n = scanner.nextInt();

        int[] arr = Generate_array(n);
        // int[] arr = Print_elements(n); //#9

        System.out.println("массив: ");   //#8
        Print_array(arr);

        int sum = Sum_elements(arr);  //#10
        System.out.println("Сумма всех элементов массива: " + sum);

        int even = Even_elements(arr); //#11
        System.out.println("Четных чисел: " + even);

        System.out.println("Введите начало отрезка: "); //#12
        int a = scanner.nextInt();
        System.out.println("Введите конец отрезка: ");
        int b = scanner.nextInt();
        int belongs = belongToSegment(arr, a, b);
        System.out.println("Количество элементов, принадлежащих отрезку [" + a + "; " + b + "]: " + belongs);

        boolean positive = Positive_elements(arr); //#13
        System.out.println("Все элементы положительные: " + (positive ? "да" : "нет"));

        Reversed(arr); //#14
        System.out.println("Массив в обратном порядке: ");
        Print_array(arr);
    }
}
