import java.util.concurrent.*;
import java.util.*;

// Requires Java 21+ for virtual threads (Executors.newVirtualThreadPerTaskExecutor)
public class VirtualThreadsExecutorService {

    // Simulates a task such as an I/O bound operation (e.g., DB call, API call)
    static String simulateTask(int taskId) throws InterruptedException {
        Thread.sleep(1000); // simulate blocking I/O
        return "Task " + taskId + " completed on " + Thread.currentThread();
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        int numberOfTasks = 10;

        System.out.println("===== Using Virtual Threads (Java 21+) =====");
        long startVirtual = System.currentTimeMillis();

        try (ExecutorService virtualExecutor = Executors.newVirtualThreadPerTaskExecutor()) {
            List<Future<String>> futures = new ArrayList<>();
            for (int i = 1; i <= numberOfTasks; i++) {
                int taskId = i;
                futures.add(virtualExecutor.submit(() -> simulateTask(taskId)));
            }
            for (Future<String> future : futures) {
                System.out.println(future.get());
            }
        }

        long endVirtual = System.currentTimeMillis();
        System.out.println("Virtual Threads total time: " + (endVirtual - startVirtual) + " ms");

        System.out.println("\n===== Using Traditional Fixed Thread Pool =====");
        long startFixed = System.currentTimeMillis();

        try (ExecutorService fixedExecutor = Executors.newFixedThreadPool(4)) {
            List<Future<String>> futures = new ArrayList<>();
            for (int i = 1; i <= numberOfTasks; i++) {
                int taskId = i;
                futures.add(fixedExecutor.submit(() -> simulateTask(taskId)));
            }
            for (Future<String> future : futures) {
                System.out.println(future.get());
            }
        }

        long endFixed = System.currentTimeMillis();
        System.out.println("Fixed Thread Pool total time: " + (endFixed - startFixed) + " ms");

        System.out.println("\nNote: Virtual threads are lightweight and managed by the JVM, ");
        System.out.println("making them ideal for handling thousands of concurrent blocking (I/O-bound) tasks");
        System.out.println("with far less memory overhead than platform threads.");
    }
}
