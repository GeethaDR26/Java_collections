package com.collection_framework;

import java.util.LinkedList;
import java.util.Scanner;

public class OccuranceLList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the list");
        int size = sc.nextInt();
        LinkedList<String> list = new LinkedList<>();
        System.out.println("Enter the elements in the list");
        for(int i = 0; i < size; i++){
            list.add(sc.next());
        }
        System.out.println("Enter the book title to search:");
        String title = sc.next();

        int first = list.indexOf(title);
        int last = list.lastIndexOf(title);

        System.out.println("The list contains the book title: " + title);
        System.out.println("The first occurance of the book" + first);
        System.out.println("The last occurance of the book" + last);
    }
}
