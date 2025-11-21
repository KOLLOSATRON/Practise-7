package practise7.two;

import java.util.Date;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class DateComparison {
    public static void main(String[] args) {
        // Создаём объект Scanner для ввода данных
        Scanner scanner = new Scanner(System.in);

        // Запрашиваем у пользователя ввод даты
        System.out.print("Введите дату в формате dd-MM-yyyy: ");
        String userInput = scanner.nextLine();

        // Получаем текущую дату
        Date currentDate = new Date();

        // Парсим введённую пользователем дату
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        try {
            Date userDate = dateFormat.parse(userInput);
            compareDates(currentDate, userDate);
        } catch (ParseException e) {
            System.out.println("Ошибка: некорректный формат даты. Попробуйте снова.");
        }

        // Закрываем сканер
        scanner.close();
    }

    private static void compareDates(Date currentDate, Date userDate) {
        if (userDate.before(currentDate)) {
            System.out.println("Введенная дата раньше текущей.");
        } else if (userDate.after(currentDate)) {
            System.out.println("Введенная дата позже текущей.");
        } else {
            System.out.println("Введенная дата совпадает с текущей.");
        }
    }
}
