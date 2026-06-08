package com.cg.thread;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyDataThread extends Thread {

    private FileInputStream source;
    private FileOutputStream target;

    public CopyDataThread(FileInputStream source,
                          FileOutputStream target) {
        this.source = source;
        this.target = target;
    }

    @Override
    public void run() {

        int ch;
        int count = 0;

        try {

            while ((ch = source.read()) != -1) {

                target.write(ch);
                count++;

                if (count % 10 == 0) {

                    System.out.println("10 characters are copied");

                    try {
                        Thread.sleep(5000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }

            System.out.println("File Copy Completed");

            source.close();
            target.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}