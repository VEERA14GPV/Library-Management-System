package com.veera.library.thread;

public class BackgroundTask extends Thread {

    @Override
    public void run() {
        System.out.println("Background task running...");
    }
}
