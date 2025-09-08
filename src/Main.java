import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double sideA = 6;
        double sideB = 4;
        double square = sideA * sideB;
        double perimetr = sideA + sideB + sideA + sideB;
        System.out.println(square);
        System.out.println(perimetr);

        final double pi = 3.14159;
        double radius = 2;
        double S = pi * radius * radius;
        System.out.println(S);
        double r = 5;
        double h = 10;
        double s = 2 * Math.PI * r * (r + h);
        System.out.println(s);
        double v = Math.PI * Math.pow(r, 2) * h;
        System.out.println(v);

        int n = 0;
        if (n < 0) {
            System.out.println("отрицательное");
        } else {
            System.out.println("положительное");
        }

        char direction = 'R';
        char direction2 = 'E';

        if (direction == 'N' && direction2 == 'E') {
            System.out.println("СевероВосток");
        } else if (direction == 'S' && direction2 == 'E') {
            System.out.println("ЮгВосток");
        } else if (direction == 'N' && direction2 == 'W') {
            System.out.println("СевероЗапад");
        } else if (direction == 'S' && direction2 == 'W') {
            System.out.println("ЮгЗапад");
        } else {
            System.out.println("такого направления нет");
        }


        // задание 10

        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите число: ");
        int number = scanner.nextInt();
        if (number % 2 == 0 && number % 3 != 0) {
            System.out.println("делится на 2");
        } else if (number % 3 == 0 && number % 2 != 0) {
            System.out.println("делится на 3");
        } else if (number % 2 == 0 && number % 3 == 0) {
            System.out.println("делится и на 2 и на 3");
        } else if (number % 2 != 0 && number % 3 != 0) {
            System.out.println("не делится ни на 2, ни на 3");
        } else {
            System.out.println("такого значения нет");
        }

        // Задание 2

        Scanner scyear = new Scanner(System.in);
        System.out.print("Введите год: ");
        int year = scanner.nextInt();
        if (year % 4 == 0 && year % 100 != 0) {
            System.out.println("Високосный");
        } else if (year % 400 == 0) {
            System.out.println("Високосный");
        } else {
            System.out.println("Не високосный");
        }

        // Задание 3
        Scanner discount = new Scanner(System.in);
        System.out.print("Введите возраст: ");
        int yearOld = scanner.nextInt();
        System.out.println("Введите сумму: ");
        double money = scanner.nextDouble();
        if (money >= 1000 && yearOld >= 65) {
            System.out.println("скидка " + money * 20 / 100 + "р");
        } else if (money < 1000 && yearOld >= 65) {
            System.out.println("скидка " + money * 5 / 100 + "р");
        } else if (money >= 1000 && yearOld < 65) {
            System.out.println("скидка " + money * 15 / 100 + "р");
        } else if (money < 1000 && yearOld < 65) {
            System.out.println("Без скидки");
        }
    }
}

