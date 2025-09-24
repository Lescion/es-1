package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Hello world!
 */
public final class App {
    private App() {
    }

    /**
     * Says hello to the world.
     * @param args The arguments of the program.
          * @throws InterruptedException 
          */
         public static void main(String[] args) throws InterruptedException {
        mythread cavallo1 = new mythread("john");
        mythread cavallo2 = new mythread("frank");
        mythread cavallo3 = new mythread("samu");
        mythread cavallo4 = new mythread("paki");

        List<mythread> cavalli = Arrays.asList(cavallo1, cavallo2, cavallo3, cavallo4);


        cavallo1.start();
        cavallo2.start();
        cavallo3.start();
        cavallo4.start();

        cavallo1.join();
        cavallo2.join();
        cavallo3.join();
        cavallo4.join();


                cavalli.sort(Comparator.comparingInt(mythread::getTempoCorsa));

        System.out.println("Classifica finale:");
        for (int i = 0; i < cavalli.size(); i++) {
            mythread cavallo = cavalli.get(i);
            System.out.println((i + 1) + ". " + cavallo.getNome() + " - Tempo: " + cavallo.getTempoCorsa() + " ms");
        }
    }
}
