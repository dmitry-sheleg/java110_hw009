import java.util.Random;
import java.util.Scanner;

public class Main {

    public static final int SIZE = 8;

    public static void main(String[] args) {

        int[][] colors = new int[SIZE][SIZE];

        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                // для случайных значений воспользуемся готовым решением из библиотеки java.util.Random
                colors[i][j] = random.nextInt(256);
            }
        }
        printColors(colors);

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Выберите вариант поворота матрицы по часовой стрелке");
            System.out.println("(1 - на 90 градусов, 2 - на 180 градусов, 3 - на 270 градусов, end - выход):");
            String choice = scanner.nextLine();

            if (choice.equals("1") || choice.equals("2") || choice.equals("3")) {
                for (int i = 0; i < Integer.parseInt(choice); i++) {
                    colors = rotateArray(colors);
                }
                printColors(colors);
            } else if (choice.equals("end")) {
                break;
            }else {
                System.out.println("Неизвестное значение, повторите ввод.");
            }
        }
    }

    public static void printColors(int[][] colors) {
        for (int i = 0; i < colors.length; i++) {
            for (int j = 0; j < colors.length; j++) {
                // %4d означает, что мы под каждый номер резервируем 4 знака
                // (незанятые будут заполнены пробелами)
                // таким образом, у нас получится ровная таблица
                System.out.format("%4d", colors[i][j]);
            }
            // Переход на следующую строку
            System.out.println();
        }
    }

    public static int[][] rotateArray(int[][] inpArray) {
        int[][] rotatedArray = new int[inpArray.length][inpArray.length];
        for (int i = 0; i < inpArray.length; i++) {
            for (int j = 0; j < inpArray.length; j++) {
                rotatedArray[i][j] = inpArray[inpArray.length - j - 1][i];
            }
        }
        return rotatedArray;
    }
}
