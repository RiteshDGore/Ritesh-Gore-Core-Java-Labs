package com.ritesh.lab9.ex1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Exercise1 {
	public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        executor.submit(new MyTask("Task-1"));
        executor.submit(new MyTask("Task-2"));
        executor.submit(new MyTask("Task-3"));
        executor.submit(new MyTask("Task-4"));
        executor.submit(new MyTask("Task-5"));

        executor.shutdown();
    }
}
