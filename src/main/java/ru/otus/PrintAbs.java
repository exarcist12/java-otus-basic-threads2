package ru.otus;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PrintAbs {
    private volatile char currentSymbol = 'A';


    public static void main(String[] args) {
        PrintAbs waitNotifyApp = new PrintAbs();
        ExecutorService service = Executors.newFixedThreadPool(3);
        service.execute(()->{
            waitNotifyApp.printA();
        });
        service.execute(()->{
            waitNotifyApp.printB();
        });
        service.execute(()->{
            waitNotifyApp.printC();
        });
        service.shutdown();

    }

    public void printA() {
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(100);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            synchronized (this) {
                while (currentSymbol != 'A') {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.print("A");
                currentSymbol = 'B';
                notifyAll();
            }
        }
    }

    public void printB() {
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(100);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            synchronized (this) {
                while (currentSymbol != 'B') {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.print("B");
                currentSymbol = 'C';
                notifyAll();
            }
        }
    }

    public void printC() {
        for (int i = 0; i < 10; i++) {
            try {
                Thread.sleep(100);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            synchronized (this) {
                while (currentSymbol != 'C') {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
                System.out.print("C");
                currentSymbol = 'A';
                notifyAll();
            }
        }
    }
}

