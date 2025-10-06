package com.collection_framework;

import java.util.ArrayList;
import java.util.Scanner;

public class AddFirst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the ArrayList");
        int size = sc.nextInt();
        System.out.println("Enter the elements in the ArrayList");
        ArrayList<String> list = new ArrayList<String>();
        for (int i = 0; i < size; i++) {
            list.add(sc.next());
        }
        System.out.println("The list is: " + list);

        System.out.println("Enter the new element to ad");
        String elem =  sc.next();
        list.addFirst(elem);

        System.out.println("The updated is " + list);
    }
}
