package com.collection_framework;

import java.util.LinkedList;
import java.util.Scanner;

public class ComparingList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the list1");
        int size1 = sc.nextInt();
        System.out.println("Enter the size of the list2");
        int size2 = sc.nextInt();

        if (size1 != size2) {
            System.out.println("we cannot compare elements");
        } else {
            System.out.println("Go ahead:");
        }

        LinkedList<Integer> list1 = new LinkedList<>();
        System.out.println("ENter the elements to list1");
        for (int i = 0 ; i < size1 ; i++) {
            list1.add(sc.nextInt());
        }
        LinkedList<Integer> list2 = new LinkedList<>();
        System.out.println("Enter the elements to list2");
        for (int i = 0 ; i < size2 ; i++) {
            list2.add(sc.nextInt());
        }

        if (list1.equals(list2)) {
            System.out.println("The lists are the same");
        }  else {
            System.out.println("The lists are not the same");
        }


    }
}
