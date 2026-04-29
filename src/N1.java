import java.util.Scanner;

public class N1 {
    public static void main(String[] args) {
        String input;
        int sum = 0, left, main, right;
        String[] array;
        boolean first = true;
        Scanner scanner = new Scanner(System.in);

        for (;;) {

            try {
                System.out.print("Введите числа через пробел -> ");
                input = scanner.nextLine();
                array = input.split(" ");
                for (int i = 0; i < array.length; i++) {
                    sum += Integer.parseInt(array[i]);
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please, try again");
                sum = 0;
                continue;
            }

            System.out.println("Сумма элементов в массиве равна: " + sum);
            System.out.println("Количество элементов в массиве: " + array.length);

            for (int i = 1; i < array.length - 1; i++) {
                left = Integer.parseInt(array[i - 1]);
                right = Integer.parseInt(array[i + 1]);
                main = Integer.parseInt(array[i]);
                if ((left < main) && (main > right)) {
                    if (!first) {
                        System.out.print(" ");
                    }
                    System.out.print(main);
                    first = false;
                }
            }
            break;
        }
    }
}