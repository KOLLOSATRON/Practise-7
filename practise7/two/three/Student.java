package practise7.two.three;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Student {
    private String name;
    private Date birthDate;

    // Конструктор
    public Student(String name, Date birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    // Метод для получения даты рождения в заданном формате
    public String getFormattedBirthDate(String format) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format);
        return dateFormat.format(birthDate);
    }

    // Переопределение метода toString
    @Override
    public String toString() {
        return "Студент: " + name + ", Дата рождения: " + getFormattedBirthDate("dd-MM-yyyy");
    }
}

