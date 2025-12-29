import java.io.*;
import java.util.*;

// Класс Фабрика
class Фабрика implements Comparable<Фабрика> {
    private String название;
    private int количествоСотрудников;
    private int количествоЦехов;
    private String фамилияДиректора;

    // Конструктор
    public Фабрика(String название, int количествоСотрудников, int количествоЦехов, String фамилияДиректора) {
        this.название = название;
        this.количествоСотрудников = количествоСотрудников;
        this.количествоЦехов = количествоЦехов;
        this.фамилияДиректора = фамилияДиректора;
    }

    // Get методы
    public String getНазвание() { return название; }
    public int getКоличествоСотрудников() { return количествоСотрудников; }
    public int getКоличествоЦехов() { return количествоЦехов; }
    public String getФамилияДиректора() { return фамилияДиректора; }

    // Сортировка по названию
    @Override
    public int compareTo(Фабрика other) {
        return this.название.compareTo(other.название);
    }

    // Удобный вывод
    @Override
    public String toString() {
        return String.format("%s | Сотрудники: %d | Цехов: %d | Директор: %s",
                название, количествоСотрудников, количествоЦехов, фамилияДиректора);
    }
}

public class Main {
    public static void main(String[] args) {
        List<Фабрика> factories = new ArrayList<>();

        // Чтение объектов из файла factories.txt
        try (Scanner scanner = new Scanner(new File("src/factories.txt"))) {
            while (scanner.hasNext()) {
                String название = scanner.next();
                int сотрудники = scanner.nextInt();
                int цехи = scanner.nextInt();
                String директор = scanner.next();
                factories.add(new Фабрика(название, сотрудники, цехи, директор));
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

        // Сортировка коллекции
        Collections.sort(factories);

        // Запись результата в другой файл
        try (PrintWriter writer = new PrintWriter(new File("sorted_factories.txt"))) {
            for (Фабрика f : factories) {
                writer.println(f.toString());
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }

        // Вывод на экран
        System.out.println("Отсортированные фабрики:");
        for (Фабрика f : factories) {
            System.out.println(f);
        }
    }
}
