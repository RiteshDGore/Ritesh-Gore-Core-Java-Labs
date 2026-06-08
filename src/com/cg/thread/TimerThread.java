package com.cg.thread;

import java.time.LocalTime;

public class TimerThread implements Runnable {

    @Override
    public void run() {

        while (true) {

            System.out.println("Current Time: " + LocalTime.now());

            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}