package com.ritesh.lab9.ex1;

class MyTask implements Runnable {

    private String taskName;

    public MyTask(String taskName) {
        this.taskName = taskName;
    }

    @Override
    public void run() {

        System.out.println(
                taskName +
                " executed by " +
                Thread.currentThread().getName());

        try {
            Thread.sleep(2000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}