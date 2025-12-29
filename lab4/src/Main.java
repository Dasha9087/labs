import java.util.Random;

class Icecream {
    private String название;
    private boolean наличиеШоколада;
    private double процентЖирности;

    // Конструктор с полным набором параметров
    public Icecream(String название, boolean наличиеШоколада, double процентЖирности) {
        this.название = название;
        this.наличиеШоколада = наличиеШоколада;
        this.процентЖирности = процентЖирности;
    }

    // Get методы
    public String getНазвание() { return название; }
    public boolean isНаличиеШоколада() { return наличиеШоколада; }
    public double getПроцентЖирности() { return процентЖирности; }
}

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        // Создаём массив из 10 объектов
        Icecream[] icecreams = new Icecream[10];

        for (int i = 0; i < icecreams.length; i++) {
            String name = "Мороженое_" + (i + 1);
            boolean chocolate = random.nextBoolean(); // случайно: есть шоколад или нет
            double fat = 5 + random.nextDouble() * 15; // процент жирности от 5 до 20
            icecreams[i] = new Icecream(name, chocolate, fat);
        }

        // Вывод массива
        System.out.println("Список мороженого:");
        for (Icecream ice : icecreams) {
            System.out.printf("%s | шоколад: %s | жирность: %.2f%%\n",
                    ice.getНазвание(),
                    ice.isНаличиеШоколада() ? "есть" : "нет",
                    ice.getПроцентЖирности());
        }

        // Подсчёт среднего процента жирности и количества с шоколадом
        double sumFat = 0;
        int countChocolate = 0;

        for (Icecream ice : icecreams) {
            sumFat += ice.getПроцентЖирности();
            if (ice.isНаличиеШоколада()) {
                countChocolate++;
            }
        }

        double avgFat = sumFat / icecreams.length;

        // Вывод результатов
        System.out.printf("\nСредний процент жирности: %.2f%%\n", avgFat);
        System.out.println("Количество мороженых с шоколадом: " + countChocolate);
    }
}
