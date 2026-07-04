import java.util.*;

public class Main {
    // Общая карта для подсчёта частот: ключ — количество 'R', значение — сколько раз встретилось
    public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

    public static void main(String[] args) throws InterruptedException {
        final int THREADS = 1000;
        List<Thread> threads = new ArrayList<>();

        // Запуск потоков
        for (int i = 0; i < THREADS; i++) {
            Thread t = new Thread(() -> {
                String route = generateRoute("RLRFR", 100);
                int countR = 0;
                for (char c : route.toCharArray()) {
                    if (c == 'R') countR++;
                }
                // Блок синхронизации для безопасного обновления карты
                synchronized (sizeToFreq) {
                    sizeToFreq.put(countR, sizeToFreq.getOrDefault(countR, 0) + 1);
                }
            });
            threads.add(t);
            t.start();
        }

        // Ожидание завершения всех потоков
        for (Thread t : threads) {
            t.join();
        }

        // Поиск самой частой частоты
        int maxFreq = 0;
        int mostCommonCount = 0;
        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                mostCommonCount = entry.getKey();
            }
        }

        // Вывод результатов
        System.out.println("Самое частое количество повторений " + mostCommonCount +
                " (встретилось " + maxFreq + " раз)");
        System.out.println("Другие размеры:");
        for (Map.Entry<Integer, Integer> entry : sizeToFreq.entrySet()) {
            if (entry.getKey() != mostCommonCount) {
                System.out.println("- " + entry.getKey() + " (" + entry.getValue() + " раз)");
            }
        }
    }

    // Генератор случайного маршрута (из условия)
    public static String generateRoute(String letters, int length) {
        Random random = new Random();
        StringBuilder route = new StringBuilder();
        for (int i = 0; i < length; i++) {
            route.append(letters.charAt(random.nextInt(letters.length())));
        }
        return route.toString();
    }
}
