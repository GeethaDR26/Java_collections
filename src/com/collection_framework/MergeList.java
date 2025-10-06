package com.collection_framework;

import java.util.ArrayList;
import java.util.Scanner;

public class MergeList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the list 1");
        int n1 = sc.nextInt();
        System.out.println("Enter the data to the list1:");
        ArrayList<Integer> list1 = new ArrayList<>();
        for (int i = 0; i < n1; i++) {
            list1.add(sc.nextInt());
        }

        System.out.println("Enter the size of the list2:");
        int n2 = sc.nextInt();
        System.out.println("Enter the data to the list2:");
        ArrayList<Integer> list2 = new ArrayList<>();
        for (int i = 0; i < n2; i++) {
            list2.add(sc.nextInt());
        }

        ArrayList<Integer> list3 = new ArrayList<>(list1);
        list3.addAll(list2);

        System.out.println("The elements in list 1: " + list1);
        System.out.println("The elements in list 2: " + list2);
        System.out.println("The merged list is: " + list3);
    }
}
