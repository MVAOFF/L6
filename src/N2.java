import java.util.Scanner;

public class N2 {
    public static void main(String[] args) {
        String[] arrayOne, arrayTwo;
        boolean first = true;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите значения первого массива -> ");
        arrayOne = scanner.nextLine().split(" ");
        System.out.print("Введите значения второго массива -> ");
        arrayTwo = scanner.nextLine().split(" ");

        for (String str: arrayTwo) {
            for (String str2: arrayOne) {
                if (str.equalsIgnoreCase(str2)){
                    if (!first) {
                        System.out.print(" ");
                    }
                    System.out.print(str);
                    first = false;
                }
            }
        }
    }
}