package com.cg.thread;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileProgram {

    public static void main(String[] args) {

        try {

            FileInputStream source =
                    new FileInputStream("source");

            FileOutputStream target =
                    new FileOutputStream("target");

            CopyDataThread thread =
                    new CopyDataThread(source, target);

            thread.start();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}