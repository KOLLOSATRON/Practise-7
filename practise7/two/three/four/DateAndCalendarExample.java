package practise7.two.three.four;

import java.util.Date;
import java.util.Calendar;
import java.util.Scanner;

public class DateAndCalendarExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод данных
        System.out.print("Введите год (например, 2023): ");
        int year = scanner.nextInt();
        System.out.print("Введите месяц (1-12): ");
        int month = scanner.nextInt() - 1; // Месяца в Calendar начинаются с 0
        System.out.print("Введите число (1-31): ");
        int day = scanner.nextInt();

        System.out.print("Введите часы (0-23): ");
        int hours = scanner.nextInt();
        System.out.print("Введите минуты (0-59): ");
        int minutes = scanner.nextInt();

        // Создание объекта Date
        Date date = new Date(year - 1900, month, day, hours, minutes);

        // Создание объекта Calendar
        Calendar calendar = Calendar.getInstance();
        calendar.set(year, month, day, hours, minutes, 0); // Устанавливаем секунды в 0
        calendar.set(Calendar.MILLISECOND, 0); // Убираем миллисекунды

        // Вывод объектов
        System.out.println("Созданный объект Date: " + date);
        System.out.println("Созданный объект Calendar: " + calendar.getTime());

        // Закрываем сканер
        scanner.close();
    }
}
