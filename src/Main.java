import java.util.concurrent.ForkJoinPool;

//  5: В основном методе создайте экземпляр FactorialTask

public static void main(String[] args) {
    int n = 10;  // число для вычисления факториала

    // 5: создаем ForkJoinPool
    ForkJoinPool forkJoinPool = new ForkJoinPool();  // ← пул потоков

    //  создаем экземпляр FactorialTask с числом n
    FactorialTask factorialTask = new FactorialTask(n);  // ← экземпляр задачи
    // (выполнен пункт 5 начало)

    //  запускаем задачу в ForkJoinPool
    long result = forkJoinPool.invoke(factorialTask);  // ← запуск и получение результата
    // (выполнен пункт 5 конец)

    // 6: Выведите результат вычисления факториала
    System.out.println("Факториал " + n + "! = " + result);
    // (выполнен пункт 6)

    // Закрываем пул
    forkJoinPool.shutdown();
}