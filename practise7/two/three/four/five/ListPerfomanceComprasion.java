package practise7.two.three.four.five;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class ListPerfomanceComprasion {
    private static final int NUM_OPERATIONS = 100000; // количество операций
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        // Сравнение производительности ArrayList
        System.out.println("Сравнение производительности ArrayList:");
        measureArrayListPerformance();

        // Сравнение производительности LinkedList
        System.out.println("\nСравнение производительности LinkedList:");
        measureLinkedListPerformance();
    }

    private static void measureArrayListPerformance() {
        List<Integer> arrayList = new ArrayList<>();

        // Вставка
        long startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERATIONS; i++) {
            arrayList.add(RANDOM.nextInt());
        }
        long endTime = System.nanoTime();
        System.out.println("Время вставки: " + (endTime - startTime) / 1_000_000 + " мс");

        // Удаление
        startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERATIONS / 10; i++) { // Удаляем 10% элементов
            arrayList.remove(RANDOM.nextInt(arrayList.size()));
        }
        endTime = System.nanoTime();
        System.out.println("Время удаления: " + (endTime - startTime) / 1_000_000 + " мс");

        // Поиск по образцу
        startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERATIONS / 10; i++) {
            arrayList.contains(RANDOM.nextInt());
        }
        endTime = System.nanoTime();
        System.out.println("Время поиска: " + (endTime - startTime) / 1_000_000 + " мс");
    }

    private static void measureLinkedListPerformance() {
        List<Integer> linkedList = new LinkedList<>();

        // Вставка
        long startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERATIONS; i++) {
            linkedList.add(RANDOM.nextInt());
        }
        long endTime = System.nanoTime();
        System.out.println("Время вставки: " + (endTime - startTime) / 1_000_000 + " мс");

        // Удаление
        startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERATIONS / 10; i++) {
            linkedList.remove(RANDOM.nextInt(linkedList.size()));
        }
        endTime = System.nanoTime();
        System.out.println("Время удаления: " + (endTime - startTime) / 1_000_000 + " мс");

        // Поиск по образцу
        startTime = System.nanoTime();
        for (int i = 0; i < NUM_OPERATIONS / 10; i++) {
            linkedList.contains(RANDOM.nextInt());
        }
        endTime = System.nanoTime();
        System.out.println("Время поиска: " + (endTime - startTime) / 1_000_000 + " мс");
    }
}
