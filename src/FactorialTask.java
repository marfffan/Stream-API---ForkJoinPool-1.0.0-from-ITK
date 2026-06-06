//  1: Реализуйте класс FactorialTask, который расширяет RecursiveTask

import java.util.concurrent.RecursiveTask;

public class FactorialTask extends RecursiveTask<Long> {
    // FactorialTask наследуется от RecursiveTask

    private final int n;
    private static final int THRESHOLD = 5;

    // 2: В конструкторе FactorialTask передайте число n
    public FactorialTask(int n) {
        this.n = n;
    }

    @Override
    protected Long compute() {
        // 3: В методе compute() разбейте задачу на подзадачи
        if (n <= THRESHOLD) {
            // Базовый случай: считаем напрямую без разбиения
            long result = 1;
            for (int i = 2; i <= n; i++) {
                result *= i;
            }
            return result;
        }

        // РАЗБИЕНИЕ ЗАДАЧИ НА ПОДЗАДАЧИ
        // Создаем подзадачу для вычисления (n-1)!
        FactorialTask subTask = new FactorialTask(n - 1);  // ← подзадача

        // 3: используйте fork() для асинхронного выполнения
        subTask.fork();  // fork() запускает подзадачу в другом потоке

        //  4: Используйте join() для получения результатов подзадач
        long subResult = subTask.join();  // join() ждет результат подзадачи

        // 4: комбинирование результатов
        return n * subResult;  //  комбинируем: n * (n-1)!
    }
}

