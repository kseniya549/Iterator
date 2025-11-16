import java.util.Iterator;
import java.util.Random;

public class Randoms implements Iterable<Integer> {
    protected Random random;
    public int min;
    public int max;

    public Randoms(int min, int max) {
        this.min = min;
        this.max = max;
        this.random = new Random();
    }

    @Override
    public Iterator<Integer> iterator() {
        return new Iterator<Integer>() {
            @Override
            public boolean hasNext() {
                // Бесконечная последовательность
                return true;
            }

            @Override
            public Integer next() {
                // Генерируем случайное число в диапазоне [min, max)
                // Для включения max в диапазон прибавляем 1 к разности
                return random.nextInt(max - min + 1) + min;
            }
        };

        //...
    }
}
