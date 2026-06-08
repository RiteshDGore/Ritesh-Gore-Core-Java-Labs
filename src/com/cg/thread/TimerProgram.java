package com.cg.thread;

public class TimerProgram {

    public static void main(String[] args) {

        TimerThread timer = new TimerThread();

        Thread t = new Thread(timer);

        t.start();
    }
}