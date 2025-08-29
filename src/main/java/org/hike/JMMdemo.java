package org.hike;

public class JMMdemo {


    private static volatile boolean flag = false;

    public static void main (String[] args) throws InterruptedException{
        Thread writer = new Thread(() -> {
            try { Thread.sleep(2000); } catch (InterruptedException e){}
            flag = true;
            System.out.println("Writer set flag = true");
        });

        Thread reader = new Thread(() -> {
            while (!flag) {
                Thread.onSpinWait();
                // busy-wait
            }
            System.out.println("Reader saw flag = " + flag);
        });

        writer.start();
        reader.start();

        writer.join();
        reader.join();
    }
}
