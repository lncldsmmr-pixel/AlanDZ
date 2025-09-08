import java.util.Scanner;

public class Direction {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите направление: ");
        String direction = scanner.next();
        if (direction.equals("N")) {
            System.out.println("Север");
        } else if (direction.equals("S")) {
            System.out.println("Юг");
        } else if (direction.equals("W")) {
            System.out.println("Запад");
        } else if (direction.equals("E")) {
            System.out.println("Восток");
        } else if (direction.equals("SW")) {
            System.out.println("ЮгоЗапад");
        } else if (direction.equals("SE")) {
            System.out.println("ЮгоВосток");
        } else if (direction.equals("NW")) {
            System.out.println("СевероЗапад");
        } else if (direction.equals("NE")) {
            System.out.println("СевероВосток");
        } else {
            System.out.println("такого направления нет");
        }

    }
}
