package com.collection_framework;

import java.util.ArrayList;
import java.util.Scanner;

public class AL_operation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of items you want to add: ");
        int n = sc.nextInt();
        System.out.println("Enter the elements to the array list:");

        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        System.out.println("Size of the array list : " + list.size());
        System.out.println("_________________________________________");
        System.out.println("Enter the index to update and new element:");
        int index = sc.nextInt();
        int newValue = sc.nextInt();

        if (index >= 0 && index < list.size()) {
            list.set(index, newValue); // replaces element at index
        } else {
            System.out.println("Invalid index!");
        }

        for (int num : list) {
            System.out.print(num + " ");
        }

        System.out.println("Enter the index to remove:");
        int removeIndex = sc.nextInt();
        if (removeIndex >= 0 && removeIndex < list.size()) {
            list.remove(removeIndex);
            System.out.println("The updated array is:");
            for (int num : list) {
                System.out.print(num + " ");
            }
        } else {
            System.out.println("Invalid index!");
        }
        System.out.println("Enter the index to get perticular element:");

        int elem = sc.nextInt();
        System.out.println("The element is " + list.get(elem));
    }
}
