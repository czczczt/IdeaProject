package task3;

import java.util.Scanner;

public class E {
    public static double withoutNds(double[] data) {
        return (data[0] / (100 + data[1])) * 100;
    }

    public static double[] inputNum() {
        double[] data = new double[2];
        System.out.print("Введите цену товара: ");
        data[0] = read(2);
        System.out.print("Введите НДС: ");
        data[1] = read(2);
        return data;
    }
    public static void printRes(double without) {
        System.out.printf("Стоимость товара: %.2f%n", without);
    }

    public static double read(int type) {
        Scanner scanner = new Scanner(System.in);
        double num = 0;
        boolean f = false;
        if (type == 1) {
            try {
                return scanner.nextInt();
            } catch (Exception e) {
                return -1;
            }
        }
        while (!f) {
            try {
                num = scanner.nextDouble();
                if (num > 0) {
                    f = true;
                } else {
                    System.out.println("Число не может быть отрицательным или равным нулб");
                }
            } catch (Exception e) {
                scanner.nextLine();
                System.out.println("Введите число");
            }
        }
        return num;
    }

    public static void main(String[] args) {
        String text = "Введите команду (1 - расчёт, 2 - информация, 3 - выход)";
        System.out.println(text);
        while (true) {
            int com = (int) read(1);
            switch (com) {
                case 1 -> {
                    double[] data = inputNum();
                    double without = withoutNds(data);
                    printRes(without);
                    System.out.println(text);
                }
                case 2 -> {
                    System.out.println("Эта программа рассчитывает стоимость товара без НДС");
                    System.out.println(text);
                }
                case 3 -> System.exit(0);
                default -> System.out.println("Команда не распознана. Повторите ввод");
            }
        }
    }
}

// Доработать программу из лабораторной работы №2:
// применить массивы для хранения параметров вычисления и передачи данных между статическими методами;
// выделить методы ввода, вычисления, вывода и проверки; сохранить меню и обработку ошибок.
// В main должна остаться координация сценария, а основная логика — в отдельных статических методах.