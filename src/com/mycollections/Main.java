/**
 *  Java program to demonstrate usage of HashMap.
 */

package com.mycollections;

import java.util.HashMap;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty HashMap.
        HashMap<String, Integer> myHM = new HashMap<>();

        // Adding values to mzHM.
        myHM.put("Potatoes", 1);
        myHM.put("Carrots", 2);
        myHM.put("Beetroot", 3);
        myHM.put("Onions", 4);
        myHM.put("Cucumbers", 5);
        myHM.put("Pees", 6);
        myHM.put("Oil", 7);
        myHM.put("Salt", 8);
        myHM.put("Pepper", 9);

        // Printing values and key to console.
        System.out.println(myHM);
        
    }
}
