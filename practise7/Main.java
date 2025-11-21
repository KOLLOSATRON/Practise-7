package practise7;

public class Main {
    public static void main(String[] args) {
        // Создаём объект DeveloperInfo
        DeveloperInfo developer = new DeveloperInfo("Иванов"); // Замените на вашу фамилию

        // Имитация работы над заданием (например, задержка на 5 секунд)
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Устанавливаем дату сдачи задания
        developer.setDateSubmitted();

        // Вывод информации
        System.out.println("Фамилия разработчика: " + developer.getLastName());
        System.out.println("Дата и время получения задания: " + developer.getFormattedDateReceived());
        System.out.println("Дата и время сдачи задания: " + developer.getFormattedDateSubmitted());
    }
}

