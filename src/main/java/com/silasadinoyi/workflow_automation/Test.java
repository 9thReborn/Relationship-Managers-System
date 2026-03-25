package com.silasadinoyi.workflow_automation;

public class Test extends Thread {
    public static int amount = 0;


    public static void main(String[] args) {
        Test thread = new Test();
        thread.start();
        while(thread.isAlive()) {
            System.out.println("Waiting...");
        }
        System.out.println("First statement in Main, amount: " + amount);
        amount++;
        System.out.println("Second statement in Main, amount: " + amount);
    }

    public void run() {
        System.out.println("First statement inside thread, amount -> " + amount);
        amount++;
        System.out.println("Second statement inside thread, amount -> " +  amount);
    }
}
